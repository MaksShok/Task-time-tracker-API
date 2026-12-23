package ru.code.tasktracker.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CreateTaskRequestInfo
{
    @NotBlank(message = "The task name should not be empty.")
    private String name;

    @Size(max = 1000)
    private String description;

    public CreateTaskRequestInfo() {}

//    public CreateTaskRequestInfo(String name, String description)
//    {
//        this.name = name;
//        this.description = description;
//    }

    public String getName() {
        return name;
    }
    public void setName(String name) {this.name = name;}

    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {this.description = description;}
}
