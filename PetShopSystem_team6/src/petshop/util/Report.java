package petshop.util;

import java.util.ArrayList;

/** A generic report that formats records of any model type. */
public class Report<T> {

    private String title;

    private ArrayList<T> items = new ArrayList<T>();

    public Report(String title) {
        this.title = title;
    }

    /** Adds a record of the report's declared type. */
    public void addItem(T item) {
        items.add(item);
    }

    public int getCount() {
        return items.size();
    }

    /** Produces the formatted report and total number of items. */
    public String generate() {
        String result = "=== " + title + " ===\n";
        for (T item : items) {
            result += item + "\n----------------------------------------\n";
        }
        if (items.isEmpty()) {
            result += "No records found.\n";
        }
        result += "Total items: " + getCount();
        return result;
    }
}
