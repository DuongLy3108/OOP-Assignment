import java.io.File;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

/**
 * Low-level text file helper used by the Operation classes (they simulate the database).
 */
public final class FileHelper {
    public static final String USERS_FILE = "data/users.txt";
    public static final String PRODUCTS_FILE = "data/products.txt";
    public static final String ORDERS_FILE = "data/orders.txt";
    public static final String FIGURE_DIR = "data/figure";
    public static final String PRODUCT_SOURCE_FILE = "data-sample/product.txt";

    private FileHelper() {}

    /** Reads all non-blank lines. Returns an empty list when the file does not exist. */
    public static List<String> readLines(String path) {
        File file = new File(path);
        List<String> result = new ArrayList<>();
        if (!file.exists()) {
            return result;
        }
        try {
            for (String line : Files.readAllLines(file.toPath(), StandardCharsets.UTF_8)) {
                if (!line.trim().isEmpty()) {
                    result.add(line.trim());
                }
            }
        } catch (IOException e) {
            throw new UncheckedIOException("Cannot read file " + path, e);
        }
        return result;
    }

    /** Overwrites the file with the given lines (creates folders when needed). */
    public static void writeLines(String path, List<String> lines) {
        write(path, lines, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING,
                StandardOpenOption.WRITE);
    }

    /** Appends the given lines to the end of the file (creates it when needed). */
    public static void appendLines(String path, List<String> lines) {
        write(path, lines, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }

    private static void write(String path, List<String> lines, StandardOpenOption... options) {
        try {
            Path target = new File(path).toPath();
            if (target.getParent() != null) {
                Files.createDirectories(target.getParent());
            }
            Files.write(target, lines, StandardCharsets.UTF_8, options);
        } catch (IOException e) {
            throw new UncheckedIOException("Cannot write file " + path, e);
        }
    }
}
