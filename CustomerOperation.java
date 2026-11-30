import java.util.ArrayList;
import java.util.List;

/**
 * Operations related to customers (Singleton).
 */
public class CustomerOperation {
    private static final CustomerOperation INSTANCE = new CustomerOperation();

    private CustomerOperation() {}

    public static CustomerOperation getInstance() {
        return INSTANCE;
    }

    /** Email format: username@domain.extension. */
    public boolean validateEmail(String userEmail) {
        return userEmail != null
                && userEmail.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)*\\.[A-Za-z]{2,}$");
    }

    /** Mobile: exactly 10 digits, starting with 04 or 03. */
    public boolean validateMobile(String userMobile) {
        return userMobile != null && userMobile.matches("^0[34][0-9]{8}$");
    }

    /**
     * Validates the values and saves a new customer into data/users.txt.
     * @return true if success, false if any value is invalid or the user name exists
     */
    public boolean registerCustomer(String userName, String userPassword,
                                    String userEmail, String userMobile) {
        UserOperation userOp = UserOperation.getInstance();
        if (!userOp.validateUsername(userName) || userOp.checkUsernameExist(userName)
                || !userOp.validatePassword(userPassword)
                || !validateEmail(userEmail) || !validateMobile(userMobile)) {
            return false;
        }
        Customer customer = new Customer(userOp.generateUniqueUserId(), userName,
                userOp.encryptPassword(userPassword), TimeHelper.now(), "customer",
                userEmail, userMobile);
        userOp.addUser(customer);
        return true;
    }

    /**
     * Updates one attribute (user_name, user_password, user_email or user_mobile)
     * of the given customer after validating the new value, then saves it to the file.
     */
    public boolean updateProfile(String attributeName, String value, Customer customerObject) {
        if (attributeName == null || value == null || customerObject == null) {
            return false;
        }
        UserOperation userOp = UserOperation.getInstance();
        List<User> users = userOp.getAllUsers();
        int index = -1;
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getUserId().equals(customerObject.getUserId())) {
                index = i;
            }
        }
        if (index < 0) {
            return false;
        }
        switch (attributeName) {
            case "user_name":
                if (!userOp.validateUsername(value) || userOp.checkUsernameExist(value)) return false;
                customerObject.setUserName(value);
                break;
            case "user_password":
                if (!userOp.validatePassword(value)) return false;
                customerObject.setUserPassword(userOp.encryptPassword(value));
                break;
            case "user_email":
                if (!validateEmail(value)) return false;
                customerObject.setUserEmail(value);
                break;
            case "user_mobile":
                if (!validateMobile(value)) return false;
                customerObject.setUserMobile(value);
                break;
            default:
                return false;
        }
        users.set(index, customerObject);
        userOp.saveAllUsers(users);
        return true;
    }

    /** Deletes the customer with the given id. Admins cannot be deleted. */
    public boolean deleteCustomer(String customerId) {
        UserOperation userOp = UserOperation.getInstance();
        List<User> users = userOp.getAllUsers();
        boolean removed = users.removeIf(u -> u instanceof Customer && u.getUserId().equals(customerId));
        if (removed) {
            userOp.saveAllUsers(users);
        }
        return removed;
    }

    /** Returns the customer with the given id, or null. */
    public Customer getCustomerById(String customerId) {
        for (User u : UserOperation.getInstance().getAllUsers()) {
            if (u instanceof Customer && u.getUserId().equals(customerId)) {
                return (Customer) u;
            }
        }
        return null;
    }

    /** Retrieves one page (max 10) of customers. */
    public CustomerListResult getCustomerList(int pageNumber) {
        List<Customer> customers = new ArrayList<>();
        for (User u : UserOperation.getInstance().getAllUsers()) {
            if (u instanceof Customer) {
                customers.add((Customer) u);
            }
        }
        return new CustomerListResult(customers, pageNumber);
    }

    /** Removes all customers from data/users.txt (admin accounts are kept). */
    public void deleteAllCustomers() {
        UserOperation userOp = UserOperation.getInstance();
        List<User> users = userOp.getAllUsers();
        users.removeIf(u -> u instanceof Customer);
        userOp.saveAllUsers(users);
    }
}
