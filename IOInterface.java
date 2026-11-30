import java.util.List;
import java.util.Scanner;

/**
 * Handles ALL user interaction. System.out and Scanner exist only in this class.
 */
public class IOInterface {
    private static final IOInterface INSTANCE = new IOInterface();
    private final Scanner scanner = new Scanner(System.in);

    private IOInterface() {}

    public static IOInterface getInstance() {
        return INSTANCE;
    }

    /**
     * Accepts one line of user input, split by whitespace.
     * Extra arguments are ignored; missing arguments are filled with empty strings.
     */
    public String[] getUserInput(String message, int numOfArgs) {
        System.out.print(message);
        if (!scanner.hasNextLine()) {
            System.out.println();
            System.out.println("Input closed. Exiting the system.");
            System.exit(0);
        }
        String line = scanner.nextLine().trim();
        String[] parts = line.isEmpty() ? new String[0] : line.split("\\s+");
        String[] result = new String[numOfArgs];
        for (int i = 0; i < numOfArgs; i++) {
            result[i] = i < parts.length ? parts[i] : "";
        }
        return result;
    }

    /** Login menu: (1) Login, (2) Register, (3) Quit. */
    public void mainMenu() {
        System.out.println();
        System.out.println("====== E-Commerce System ======");
        System.out.println("1. Login");
        System.out.println("2. Register");
        System.out.println("3. Quit");
        System.out.println("===============================");
    }

    /** Admin menu. */
    public void adminMenu() {
        System.out.println();
        System.out.println("====== Admin Menu ======");
        System.out.println("1. Show products");
        System.out.println("2. Add customers");
        System.out.println("3. Show customers");
        System.out.println("4. Show orders");
        System.out.println("5. Generate test data");
        System.out.println("6. Generate all statistical figures");
        System.out.println("7. Delete all data");
        System.out.println("8. Logout");
        System.out.println("========================");
    }

    /** Customer menu. */
    public void customerMenu() {
        System.out.println();
        System.out.println("====== Customer Menu ======");
        System.out.println("1. Show profile");
        System.out.println("2. Update profile");
        System.out.println("3. Show products (user input could be \"3 keyword\" or \"3\")");
        System.out.println("4. Show history orders");
        System.out.println("5. Generate all consumption figures");
        System.out.println("6. Logout");
        System.out.println("===========================");
    }

    /**
     * Prints one page of a list (listType: "Customer", "Product" or "Order")
     * with row numbers, the page number and the navigation hint of the role.
     */
    public void showList(String userRole, String listType, List<?> objectList,
                         int pageNumber, int totalPages) {
        System.out.println();
        System.out.println("====== " + listType + " List (Page " + pageNumber + "/" + totalPages + ") ======");
        if (objectList.isEmpty()) {
            System.out.println("(No " + listType.toLowerCase() + "s found)");
        }
        for (int i = 0; i < objectList.size(); i++) {
            System.out.println(((pageNumber - 1) * PagedResult.PAGE_SIZE + i + 1) + ". " + objectList.get(i));
        }
        System.out.println();
        System.out.println("Page " + pageNumber + " of " + totalPages);
        boolean admin = "admin".equals(userRole);
        String hint = "Enter 'n' for next page, 'p' for previous page, ";
        switch (listType) {
            case "Customer":
                System.out.println(hint + "'b' to go back, or a customer ID to view details");
                break;
            case "Product":
                System.out.println(admin ? hint + "or 'b' to go back"
                        : hint + "'b' to go back, or a product ID to buy");
                break;
            default:
                System.out.println(admin ? hint + "'b' to go back, or an order ID to delete it"
                        : hint + "or 'b' to go back");
        }
    }

    /** Prints an error message and the place where it happened. */
    public void printErrorMessage(String errorSource, String errorMessage) {
        System.out.println();
        System.out.println("[ERROR] " + errorSource + ": " + errorMessage);
    }

    public void printMessage(String message) {
        System.out.println(message);
    }

    /** Prints an object using its toString() method. */
    public void printObject(Object targetObject) {
        System.out.println(targetObject);
    }
}
