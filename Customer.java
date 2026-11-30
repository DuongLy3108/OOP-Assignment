/**
 * A customer of the e-commerce system.
 */
public class Customer extends User {
    private String userEmail;
    private String userMobile;

    public Customer(String userId, String userName, String userPassword,
                    String userRegisterTime, String userRole,
                    String userEmail, String userMobile) {
        super(userId, userName, userPassword, userRegisterTime, userRole);
        this.userEmail = userEmail;
        this.userMobile = userMobile;
    }

    public Customer() {
        super();
        this.userEmail = "";
        this.userMobile = "";
    }

    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }

    public void setUserMobile(String userMobile) { this.userMobile = userMobile; }

    @Override
    public String toString() {
        String base = super.toString();
        return base.substring(0, base.length() - 1)
                + ", \"user_email\":\"" + userEmail
                + "\", \"user_mobile\":\"" + userMobile + "\"}";
    }
}
