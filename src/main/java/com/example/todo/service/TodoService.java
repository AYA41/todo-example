package com.example.todo.service;

import com.example.todo.model.Todo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TodoService {
    private List<Todo> todos = new ArrayList<>();
    private AtomicLong counter = new AtomicLong();

    public List<Todo> getAll() {
        return todos;
    }

    public void add(String title) {
        todos.add(new Todo(counter.incrementAndGet(), title));
    }

    public void delete(Long id) {
        todos.removeIf(t -> t.getId().equals(id));
    }

}