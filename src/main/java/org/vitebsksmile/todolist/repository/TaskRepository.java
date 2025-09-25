package org.vitebsksmile.todolist.repository;

import org.vitebsksmile.todolist.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    // Находим все завершенные задачи
    List<Task> findByCompletedTrue();

    // Находим все незавершенные задачи
    List<Task> findByCompletedFalse();

    // Находим задачи по заголовку (поиск)
    List<Task> findByTitleContainingIgnoreCase(String title);
}
