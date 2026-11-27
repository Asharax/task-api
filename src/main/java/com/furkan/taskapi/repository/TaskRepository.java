package com.furkan.taskapi.repository;


import com.furkan.taskapi.domain.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/*
2. Repository — TaskRepository.java (5 min)
interface TaskRepository extends JpaRepository<Task, Long>

Add one derived query: List<Task> findByDone(boolean done);


 */
public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByDone(boolean done);
}
