package petshop.util;

import java.util.ArrayList;

// Generic report class. T can be any type: Sale, Pet, Supply ...
public class Report<T> {

    private String title;
    private ArrayList<T> items = new ArrayList<T>();

    // Creates an empty report.
    public Report(String title) {
        this.title = title;
    }

    // Adds an item to the report.
    // Note: null and duplicate items are accepted; null is printed as "null".
    public void addItem(T item) {
        items.add(item);
    }

    // Returns the items.
    // Note: this is the real list, not a copy.
    public ArrayList<T> getItems() {
        return items;
    }

    // Returns the number of items.
    public int getCount() {
        return items.size();
    }

    // Builds the report text: the title, one line for each item, and the item count.
    // Note: an empty report has only the title and "Total items: 0".
    public String generate() {
        String result = "=== " + title + " ===\n";
        for (T item : items) {
            result += item + "\n";
        }
        result += "Total items: " + getCount();
        return result;
    }
}
