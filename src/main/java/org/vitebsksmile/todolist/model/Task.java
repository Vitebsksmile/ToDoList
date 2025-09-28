package org.vitebsksmile.todolist.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

@Entity
@Table(name = "tasks")
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // заголовок задачи, в БД не может быть пустым
    @NotBlank(message = "Заголовок не может быть пустым")
    @Size(min = 1, max = 255, message = "Заголовок должен быть от 1 до 255 символов")
    @Column(nullable = false)
    private String title;

    // подробное описание задачи
    @Size(max = 1000, message = "Описание не может превышать 1000 символов")
    private String description;

    // статус выполнения задачи
    private boolean completed = false;

    // дата и время создания задачи
    private LocalDateTime createdAt;

    // дата и время обновления задачи
    private LocalDateTime updatedAt;

    // Конструкторы
    public Task() {
    }

    public Task(String title, String description) {
        this.title = title;
        this.description = description;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    // Геттеры и сеттеры
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
        this.updatedAt = LocalDateTime.now();
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
        this.updatedAt = LocalDateTime.now();
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
        this.updatedAt = LocalDateTime.now();
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return "Task{"
                + "[id=" + id +
                ", title=" + title +
                ", description=" + description +
                ", completed=" + completed +
                ", createdAT=" + createdAt +
                '}';
    }
}
