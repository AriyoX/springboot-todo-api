package org.example.todo.controllers;

import org.example.todo.models.Todo;
import org.example.todo.services.TodoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController // Combination of @Controller and @ResponseBody
@RequestMapping("/api/todos") // Base URL for all methods in this class
@CrossOrigin(origins = "http://localhost:5173") // Allow requests from our React app
public class TodoController {

    @Autowired
    private TodoService todoService;

    // GET /api/todos - Get all todos
    @GetMapping
    public List<Todo> getAllTodos() {
        return todoService.getAllTodos();
    }

    // POST /api/todos - Create a new todo
    @PostMapping
    public Todo createTodo(@RequestBody Todo todo) {
        return todoService.createTodo(todo);
    }

    // PUT /api/todos/{id} - Update a todo's status
    @PutMapping("/{id}")
    public ResponseEntity<Todo> updateTodoStatus(@PathVariable Long id, @RequestBody Map<String, Boolean> request) {
        return todoService.updateTodoStatus(id, request.get("completed"))
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE /api/todos/{id} - Delete a todo
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTodoById(@PathVariable Long id) {
        todoService.deleteTodoById(id);
        return ResponseEntity.noContent().build();
    }
}