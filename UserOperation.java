import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Operations related to users (Singleton). Reads/writes data/users.txt.
 */
public class UserOperation {
    private static final UserOperation INSTANCE = new UserOperation();
    private static final String CHARS =
            "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    private UserOperation() {}

    public static UserOperation getInstance() {
        return INSTANCE;
    }

    /** Loads every user (admins and customers) from data/users.txt. */
    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        for (String line : FileHelper.readLines(FileHelper.USERS_FILE)) {
            Map<String, String> m = JsonHelper.parse(line);
            if (!m.containsKey("user_id")) {
                continue;
            }
            String id = m.get("user_id");
            String name = m.getOrDefault("user_name", "");
            String password = m.getOrDefault("user_password", "");
            String time = m.getOrDefault("user_register_time", "");
            String role = m.getOrDefault("user_role", "customer");
            if ("admin".equals(role)) {
                users.add(new Admin(id, name, password, time, role));
            } else {
                users.add(new Customer(id, name, password, time, role,
                        m.getOrDefault("user_email", ""), m.getOrDefault("user_mobile", "")));
            }
        }
        return users;
    }

    /** Overwrites data/users.txt with the given users. */
    public void saveAllUsers(List<User> users) {
        List<String> lines = new ArrayList<>();
        for (User u : users) {
            lines.add(u.toString());
        }
        FileHelper.writeLines(FileHelper.USERS_FILE, lines);
    }

    /** Appends one new user to data/users.txt. */
    public void addUser(User user) {
        FileHelper.appendLines(FileHelper.USERS_FILE, List.of(user.toString()));
    }

    /**
     * Generates a 10-digit unique user id starting with 'u_'.
     * @return e.g. 'u_1234567890'
     */
    public String generateUniqueUserId() {
        Set<String> used = new HashSet<>();
        for (User u : getAllUsers()) {
            used.add(u.getUserId());
        }
        String id;
        do {
            id = String.format("u_%010d", ThreadLocalRandom.current().nextLong(10_000_000_000L));
        } while (used.contains(id));
        return id;
    }

    /**
     * Encrypts a password: builds a random a-zA-Z0-9 string of twice the password length,
     * then for every password character appends two random characters followed by that
     * password character. The result is wrapped as ^^...$$.
     */
    public String encryptPassword(String userPassword) {
        ThreadLocalRandom random = ThreadLocalRandom.current();
        StringBuilder randomPart = new StringBuilder();
        for (int i = 0; i < userPassword.length() * 2; i++) {
            randomPart.append(CHARS.charAt(random.nextInt(CHARS.length())));
        }
        StringBuilder sb = new StringBuilder("^^");
        for (int i = 0; i < userPassword.length(); i++) {
            sb.append(randomPart, i * 2, i * 2 + 2).append(userPassword.charAt(i));
        }
        return sb.append("$$").toString();
    }

    /**
     * Decrypts a password created by encryptPassword().
     * @return the original password, or "" when the text is not a valid encrypted password
     */
    public String decryptPassword(String encryptedPassword) {
        if (encryptedPassword == null || encryptedPassword.length() < 4
                || !encryptedPassword.startsWith("^^") || !encryptedPassword.endsWith("$$")) {
            return "";
        }
        String body = encryptedPassword.substring(2, encryptedPassword.length() - 2);
        StringBuilder sb = new StringBuilder();
        for (int i = 2; i < body.length(); i += 3) {
            sb.append(body.charAt(i));
        }
        return sb.toString();
    }

    /** Verifies whether a user name is already registered. */
    public boolean checkUsernameExist(String userName) {
        for (User u : getAllUsers()) {
            if (u.getUserName().equals(userName)) {
                return true;
            }
        }
        return false;
    }

    /** User name: only letters or underscores, at least 5 characters. */
    public boolean validateUsername(String userName) {
        return userName != null && userName.matches("[A-Za-z_]{5,}");
    }

    /** Password: at least 5 characters, containing at least one letter and one digit. */
    public boolean validatePassword(String userPassword) {
        return userPassword != null && userPassword.length() >= 5
                && userPassword.matches(".*[A-Za-z].*") && userPassword.matches(".*[0-9].*");
    }

    /**
     * Checks the user name/password combination.
     * @return a Customer or Admin object if successful, null otherwise
     */
    public User login(String userName, String userPassword) {
        if (userName == null || userPassword == null || userName.isEmpty()) {
            return null;
        }
        for (User u : getAllUsers()) {
            if (u.getUserName().equals(userName)
                    && decryptPassword(u.getUserPassword()).equals(userPassword)) {
                return u;
            }
        }
        return null;
    }
}
