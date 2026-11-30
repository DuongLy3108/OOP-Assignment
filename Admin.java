/**
 * An administrator of the e-commerce system.
 */
public class Admin extends User {

    public Admin(String userId, String userName, String userPassword,
                 String userRegisterTime, String userRole) {
        super(userId, userName, userPassword, userRegisterTime,
                (userRole == null || userRole.isEmpty()) ? "admin" : userRole);
    }

    public Admin() {
        super("u_0000000000", "", "", "01-01-1970_00:00:00", "admin");
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
