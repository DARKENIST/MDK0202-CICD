package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class TodoList {
    private final List<TodoItem> items = new ArrayList<>();

    public void add(String item) {
        if (item != null) {
            item = item.trim();
            if (!item.isEmpty()) {
                items.add(new TodoItem(item));
            }
        }
    }

    public boolean remove(int index) {
        if (index >= 0 && index < items.size()) {
            items.remove(index);
            return true;
        }
        return false;
    }

    public boolean done(int index) {
        if (index >= 0 && index < items.size()) {
            items.get(index).setDone(true);
            return true;
        }
        return false;
    }

    public void clear() {
        items.clear();
    }

    public List<TodoItem> search(String query) {
        if (query == null || query.isEmpty()) {
            return new ArrayList<>(items);
        }
        return items.stream()
                .filter(item -> item.getText().toLowerCase().contains(query.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<TodoItem> getAll() {
        return new ArrayList<>(items);
    }

    public int size() {
        return items.size();
    }
}