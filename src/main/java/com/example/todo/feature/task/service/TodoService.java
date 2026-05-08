package com.example.todo.feature.task.service;

import com.example.todo.feature.task.entity.Todo;
import com.example.todo.feature.task.repository.TodoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TodoService {

    @Autowired
    TodoRepository todoRepository;

    public void saveTodo(Todo todo) {
        todoRepository.save(todo);
    }

    public List<Todo> getAllTodos(){
        return todoRepository.findAll();
    }

    public void updateTodo(Long id, Todo updateTodo) {
        Optional<Todo> existTodoOptional = todoRepository.findById(id);
        if (existTodoOptional.isPresent()){
            Todo existTodo = existTodoOptional.get();
            existTodo.setTaskContent(updateTodo.getTaskContent());
            existTodo.setCompletionStatus(updateTodo.isCompletionStatus());
            todoRepository.update(existTodo);
        }
    }

    public void deleteTodo(Long id) {
        todoRepository.delete(id);
    }
}
