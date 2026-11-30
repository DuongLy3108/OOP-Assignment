import java.util.List;

/** One page of orders. */
public class OrderListResult extends PagedResult<Order> {
    public OrderListResult(List<Order> all, int requestedPage) {
        super(all, requestedPage);
    }

    public List<Order> getOrders() { return getItems(); }
}
