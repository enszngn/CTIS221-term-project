package petshop.util;

import java.util.ArrayList;

// TODO: Auto-generated Javadoc
/**
 * The Class Report.
 *
 * @param <T> the generic type
 */
public class Report<T> {

    /** The title. */
    private String title;
    
    /** The items. */
    private ArrayList<T> items = new ArrayList<T>();

    /**
     * Instantiates a new report.
     *
     * @param title the title
     */
    public Report(String title) {
        this.title = title;
    }

    /**
     * Adds the item.
     *
     * @param item the item
     */
    public void addItem(T item) {
        items.add(item);
    }

    /**
     * Gets the items.
     *
     * @return the items
     */
    public ArrayList<T> getItems() {
        return items;
    }

    /**
     * Gets the count.
     *
     * @return the count
     */
    public int getCount() {
        return items.size();
    }

    /**
     * Generate.
     *
     * @return the string
     */
    public String generate() {
        String result = "=== " + title + " ===\n";
        for (T item : items) {
            result += item + "\n\n";
        }
        result += "Total items: " + getCount();
        return result;
    }
}
