package com.github.hipocampa.pdis.todo;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class InMemoryRepo {
    private List<Todo> todos = new ArrayList<>();

    public void save(Todo t) {
        todos.add(t);
    }

    public List<Todo> getAll(){
        return this.todos;
    }

    public Optional<Todo> getByID(String id){
        Optional<Todo> todoItem = this.todos.stream()
        .filter(todo -> todo.getId() == id)
        .findFirst();
        return todoItem;
    }
}




