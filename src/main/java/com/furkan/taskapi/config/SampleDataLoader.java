package com.furkan.taskapi.config;

import com.furkan.taskapi.domain.Task;
import com.furkan.taskapi.repository.TaskRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import java.util.List;

// H2 is in-memory, so the list is empty after every restart. Seed a few tasks so the
// live demo shows real data. Turn off with app.sample-data.enabled=false.
@Component
@ConditionalOnProperty(name = "app.sample-data.enabled", havingValue = "true", matchIfMissing = true)
public class SampleDataLoader implements CommandLineRunner {

    private final TaskRepository taskRepository;

    public SampleDataLoader(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    public void run(String... args) {
        if (taskRepository.count() > 0) {
            return;
        }
        Task done = new Task("Containerize the API with a multi-stage Dockerfile");
        done.setDone(true);
        taskRepository.saveAll(List.of(
                done,
                new Task("Deploy to OpenShift"),
                new Task("Try the API from Swagger UI")));
    }
}
