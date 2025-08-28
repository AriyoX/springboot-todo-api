package org.example.todo.services;


import org.example.todo.models.Todo;
import org.example.todo.repositories.TodoRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service // Marks this as a Spring service bean
public class TodoService {

//    @Autowired // Dependency Injection: Spring provides an instance of TodoRepository
//    private TodoRepository todoRepository;

    private final TodoRepository todoRepository;

    @Autowired
    public TodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    public List<Todo> getAllTodos() {
        return todoRepository.findAll();
    }

    public Todo createTodo(Todo todo) {
        return todoRepository.save(todo);
    }

    public Optional<Todo> updateTodoStatus(Long id, boolean completed) {
        Optional<Todo> todoOptional = todoRepository.findById(id);
        if (todoOptional.isPresent()) {
            Todo todo = todoOptional.get();
            todo.setCompleted(completed);
            return Optional.of(todoRepository.save(todo));
        }
        return Optional.empty();
    }

    public void deleteTodoById(Long id) {
        todoRepository.deleteById(id);
    }
}