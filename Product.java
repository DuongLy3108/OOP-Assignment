/**
 * Model class of a product.
 */
public class Product {
    private String proId;
    private String proModel;
    private String proCategory;
    private String proName;
    private double proCurrentPrice;
    private double proRawPrice;
    private double proDiscount;
    private int proLikesCount;

    public Product(String proId, String proModel, String proCategory,
                   String proName, double proCurrentPrice, double proRawPrice,
                   double proDiscount, int proLikesCount) {
        this.proId = proId;
        this.proModel = proModel;
        this.proCategory = proCategory;
        this.proName = proName;
        this.proCurrentPrice = proCurrentPrice;
        this.proRawPrice = proRawPrice;
        this.proDiscount = proDiscount;
        this.proLikesCount = proLikesCount;
    }

    public Product() {
        this("", "", "", "", 0.0, 0.0, 0.0, 0);
    }

    public String getProId() { return proId; }

    public String getProCategory() { return proCategory; }

    public String getProName() { return proName; }

    public double getProCurrentPrice() { return proCurrentPrice; }

    public double getProDiscount() { return proDiscount; }

    public int getProLikesCount() { return proLikesCount; }

    @Override
    public String toString() {
        return String.format("%-5s | %-12s | %-34s | $%7.2f (was $%7.2f, -%.1f%%) | Likes: %d",
            proId, proCategory, proName, proCurrentPrice, proRawPrice, proDiscount, proLikesCount);
    }
    }
    
