package com.furkan.taskapi.controller;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

public class CreateTaskRequest {
    @NotBlank(message = "Title can't be blank")
    @Size(max = 255, message = "Maximum title can be 255 character.")
    private String title;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
