package com.github.hipocampa.pdis.todo;

import java.util.List;

import com.github.hipocampa.pdis.console.ConsoleColors;

public class TodoService {
    private InMemoryRepo repo;
    public TodoService(InMemoryRepo r){
        this.repo = r;
    }

    public void addNewTodo(String todoItemTitle){
        Todo t = new Todo(todoItemTitle);
        repo.save(t);
        System.out.println("You've successfully created " + t);
    }

    public void getAllTodos(){
        System.out.println("Getting all todos:");
        List<Todo> todos = repo.getAll();
        for (Todo todo : todos) {
            System.out.println(todo);
        }
    }

    public void updateTodoItemTitle(String todoItemID, String newTodoItemTitle){
        Todo t = repo.getByID(todoItemID).get();
        String tBefore = t.getItem();
        t.setItem(newTodoItemTitle);
        System.out.println("Succesfully changed: ");
        System.out.println(ConsoleColors.RED + "OLD: "+ ConsoleColors.RESET+ tBefore);
        System.out.println(ConsoleColors.GREEN + "NEW: "+ ConsoleColors.RESET+ tBefore);
    }

    
}
