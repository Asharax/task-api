package com.furkan.taskapi.domain;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Version;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@Entity
public class Task {
    @Id
    @GeneratedValue
    private Long id;

    @Version
    private Long version;

    @NotBlank(message = "Title can't be blank")
    @Size(max = 255, message = "Maximum title can be 255 character.")
    private String title;
    private boolean done;

    public Task(String title) {
        this.title = title;
    }

    protected Task() {}

    public boolean isDone() {
        return done;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public Long getVersion() {
        return version;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDone(boolean done) {
        this.done = done;
    }

}
