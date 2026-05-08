package com.example.todo.feature.task.repository;

import com.example.todo.feature.task.entity.Todo;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public class TodoRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public Optional<Todo> findById(Long id){
        Todo todo = entityManager.find(Todo.class, id);
        return Optional.ofNullable(todo);
    }

    public List<Todo> findAll(){
       TypedQuery<Todo> typedQuery = entityManager.createQuery("FROM Todo", Todo.class);
       return typedQuery.getResultList();
    }

    @Transactional
    public void save(Todo todo){
        entityManager.persist(todo);
    }

    @Transactional
    public void update(Todo updateTodo){
        entityManager.merge(updateTodo);
    }

    @Transactional
    public void delete(Long id) {
        Todo todo = entityManager.find(Todo.class, id);
        if(todo != null)
            entityManager.remove(todo);
    }
}
