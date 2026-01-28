package com.github.hipocampa.pdis.todo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Todo {
    private String id;
    private String item;
    private LocalDateTime dateAdded;

    public Todo(){
        this.id = LocalDateTime.now().toString();
        this.item = "Unknown";
        this.dateAdded = LocalDateTime.now();
    }

    public Todo(String todoItemTitle){
        this.id = LocalDateTime.now().toString();
        this.item = todoItemTitle;
        this.dateAdded = LocalDateTime.now();

    }

    @Override
    public String toString(){
        DateTimeFormatter dtFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return "Todo {id='" + this.getId() + "', item='" + this.getItem() + "', dateAdded='" + this.getDateAdded().format(dtFormatter) + "'}";
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public LocalDateTime getDateAdded() {
        return dateAdded;
    }

    public void setDateAdded(LocalDateTime dateAdded) {
        this.dateAdded = dateAdded;
    }

}


