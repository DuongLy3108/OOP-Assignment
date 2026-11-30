/**
 * Operations related to the admin account (Singleton).
 */
public class AdminOperation {
    private static final AdminOperation INSTANCE = new AdminOperation();

    private AdminOperation() {}

    public static AdminOperation getInstance() {
        return INSTANCE;
    }

    /**
     * Creates the default admin account (admin / admin123) when the system starts.
     * The same admin account is never registered twice.
     */
    public void registerAdmin() {
        UserOperation userOp = UserOperation.getInstance();
        for (User u : userOp.getAllUsers()) {
            if ("admin".equals(u.getUserRole()) && "admin".equals(u.getUserName())) {
                return;
            }
        }
        userOp.addUser(new Admin(userOp.generateUniqueUserId(), "admin",
                userOp.encryptPassword("admin123"), TimeHelper.now(), "admin"));
    }
}
