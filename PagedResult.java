import java.util.ArrayList;
import java.util.List;

/**
 * Generic holder of one page of a list: the items, the current page and the total pages.
 * One page contains a maximum of PAGE_SIZE items.
 */
public class PagedResult<T> {
    public static final int PAGE_SIZE = 10;

    private final List<T> items;
    private final int currentPage;
    private final int totalPages;

    protected PagedResult(List<T> all, int requestedPage) {
        this.totalPages = Math.max(1, (all.size() + PAGE_SIZE - 1) / PAGE_SIZE);
        this.currentPage = Math.min(Math.max(1, requestedPage), totalPages);
        int from = (currentPage - 1) * PAGE_SIZE;
        int to = Math.min(all.size(), from + PAGE_SIZE);
        this.items = new ArrayList<>(all.subList(from, to));
    }

    protected List<T> getItems() { return items; }

    public int getCurrentPage() { return currentPage; }

    public int getTotalPages() { return totalPages; }
}
