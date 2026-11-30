import java.util.List;

/** One page of customers. */
public class CustomerListResult extends PagedResult<Customer> {
    public CustomerListResult(List<Customer> all, int requestedPage) {
        super(all, requestedPage);
    }

    public List<Customer> getCustomers() { return getItems(); }
}
