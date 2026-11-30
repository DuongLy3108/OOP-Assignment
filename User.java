/**
 * Abstract base class of Customer and Admin.
 */
public abstract class User {
    private String userId;
    private String userName;
    private String userPassword;
    private String userRegisterTime;
    private String userRole;

    /**
     * Constructs a user object.
     * @param userId           Must be unique, format: u_10 digits, such as u_1234567890
     * @param userName         The user's name
     * @param userPassword     The user's password (encrypted form when stored)
     * @param userRegisterTime Format: "DD-MM-YYYY_HH:MM:SS"
     * @param userRole         Default value: "customer"
     */
    public User(String userId, String userName, String userPassword,
                String userRegisterTime, String userRole) {
        this.userId = userId;
        this.userName = userName;
        this.userPassword = userPassword;
        this.userRegisterTime = userRegisterTime;
        this.userRole = (userRole == null || userRole.isEmpty()) ? "customer" : userRole;
    }

    /** Default constructor. */
    public User() {
        this("u_0000000000", "", "", "01-01-1970_00:00:00", "customer");
    }

    public String getUserId() { return userId; }

    public String getUserName() { return userName; }

    public void setUserName(String userName) { this.userName = userName; }

    public String getUserPassword() { return userPassword; }

    public void setUserPassword(String userPassword) { this.userPassword = userPassword; }

    public String getUserRole() { return userRole; }

    /**
     * Returns the user information as a JSON-like string.
     */
    @Override
    public String toString() {
        return "{\"user_id\":\"" + userId + "\", \"user_name\":\"" + userName
                + "\", \"user_password\":\"" + userPassword
                + "\", \"user_register_time\":\"" + userRegisterTime
                + "\", \"user_role\":\"" + userRole + "\"}";
    }
}
