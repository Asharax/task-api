package com.furkan.taskapi.service;

import com.furkan.taskapi.domain.Task;
import com.furkan.taskapi.exception.TaskNotFoundException;
import com.furkan.taskapi.repository.TaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Transactional(readOnly = true)
    public Task findById(Long id) {
        return getTaskOrThrow(id);
    }

    @Transactional(readOnly = true)
    public List<Task> findAll() {
        return taskRepository.findAll();
    }

    @Transactional
    public Task create(String title) {
        Task task = new Task(title);
        return taskRepository.save(task);
    }

    @Transactional
    public void markDone(Long id) {
        Task task = getTaskOrThrow(id);
        task.setDone(true);
    }

    @Transactional
    public void delete(Long id) {
        Task task = getTaskOrThrow(id);
        taskRepository.delete(task);
    }

    private Task getTaskOrThrow(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));
    }
}
