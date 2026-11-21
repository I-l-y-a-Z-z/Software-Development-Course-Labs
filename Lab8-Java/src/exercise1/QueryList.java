package exercise1;

import java.util.ArrayList;
import java.util.Collection;

public class QueryList<T extends QueryItem> extends ArrayList<T> {
    private static final long serialVersionUID = 1L;
    public QueryList() { }
    public QueryList(Collection<? extends T> items) { super(items); }
    public QueryList<T> getMatches(String fieldName, String value) {
        QueryList<T> matches = new QueryList<>();
        for (T item : this) if (item.matchFieldValue(fieldName, value)) matches.add(item);
        return matches;
    }
}
