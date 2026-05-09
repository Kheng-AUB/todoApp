package com.example.todo.feature.task.controller;

import com.example.todo.feature.task.entity.Todo;
import com.example.todo.feature.task.service.TodoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class TodoController {

    @Autowired
    TodoService todoService;

    @RequestMapping("/todo")
    public String getAllTodo(Model model) {
        List<Todo> listOfTodos = todoService.getAllTodos();
        model.addAttribute("listOfTodos", listOfTodos);
        return "task";
    }

    @RequestMapping(value = "/addtodo", method = RequestMethod.POST)
    public String createTodo(@ModelAttribute Todo todo) {
        todoService.saveTodo(todo);
        return "redirect:/todo";
    }

    @RequestMapping(value = "/updatetodo/{id}", method = RequestMethod.POST)
    public String updateTodo(@PathVariable("id") Long id, @ModelAttribute Todo todo) {
        todoService.updateTodo(id, todo);
        return "redirect:/todo";
    }

    @RequestMapping(value = "/deletetodo/{id}")
    public String deleteTodo(@PathVariable("id") Long id){
        todoService.deleteTodo(id);
        return "redirect:/todo";
    }
}
