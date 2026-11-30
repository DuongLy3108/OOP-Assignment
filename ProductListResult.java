import java.util.List;

/** One page of products. */
public class ProductListResult extends PagedResult<Product> {
    public ProductListResult(List<Product> all, int requestedPage) {
        super(all, requestedPage);
    }

    public List<Product> getProducts() { return getItems(); }
}
