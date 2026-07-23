package com.mcp.automated_todo.controller;

import com.mcp.automated_todo.model.Todo;
import com.mcp.automated_todo.service.TodoService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/todos")
public class TodoController {

    private final TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    @GetMapping
    public List<Todo> getAll(@RequestParam(required = false) String filter) {
        return todoService.getAll(filter);
    }

    @GetMapping("/{id}")
    public Todo getOne(@PathVariable long id) {
        return todoService.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Todo create(@RequestBody TodoRequest request) {
        return todoService.create(request.title());
    }

    @PutMapping("/{id}")
    public Todo update(@PathVariable long id, @RequestBody TodoRequest request) {
        return todoService.updateTitle(id, request.title());
    }

    @PatchMapping("/{id}/complete")
    public Todo complete(@PathVariable long id) {
        return todoService.markComplete(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable long id) {
        todoService.delete(id);
    }

    public record TodoRequest( String title) {}
}