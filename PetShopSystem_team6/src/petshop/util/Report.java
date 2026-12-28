package petshop.util;

import java.util.ArrayList;

public class Report<T> {

    private String title;
    private ArrayList<T> items = new ArrayList<T>();

    public Report(String title) {
        this.title = title;
    }

    public void addItem(T item) {
        items.add(item);
    }

    public ArrayList<T> getItems() {
        return items;
    }

    public int getCount() {
        return items.size();
    }

    public String generate() {
        String result = "=== " + title + " ===\n";
        for (T item : items) {
            result += item + "\n";
        }
        result += "Total items: " + getCount();
        return result;
    }
}
