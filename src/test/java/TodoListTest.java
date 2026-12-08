package org.example;

import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TodoListTest {

    @Test
    void addAndList() {
        TodoList t = new TodoList();
        t.add("  task1  ");
        assertEquals(1, t.size());
        assertEquals("task1", t.getAll().getFirst().getText());
    }

    @Test
    void remove() {
        TodoList t = new TodoList();
        t.add("a");
        t.add("b");
        assertTrue(t.remove(0));
        assertEquals(1, t.size());
        assertFalse(t.remove(10));
    }

    @Test
    void addEmptyIgnored() {
        TodoList t = new TodoList();
        t.add("   ");
        assertEquals(0, t.size());
    }

    @Test
    void testClear() {
        TodoList t = new TodoList();
        t.add("task1");
        t.add("task2");
        assertEquals(2, t.size());
        t.clear();
        assertEquals(0, t.size());
    }

    @Test
    void testDone() {
        TodoList t = new TodoList();
        t.add("task1");

        assertFalse(t.getAll().getFirst().isDone());
        assertTrue(t.done(0));
        assertTrue(t.getAll().getFirst().isDone());

        // Проверка выхода за границы
        assertFalse(t.done(5));
    }

    @Test
    void testSearch() {
        TodoList t = new TodoList();
        t.add("buy milk");
        t.add("buy bread");
        t.add("walk dog");

        List<TodoItem> results = t.search("buy");
        assertEquals(2, results.size());
        assertEquals("buy milk", results.get(0).getText());
        assertEquals("buy bread", results.get(1).getText());

        List<TodoItem> noResults = t.search("xyz");
        assertTrue(noResults.isEmpty());
    }
}