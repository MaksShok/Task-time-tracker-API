package ru.code.tasktracker.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public class CreateTimeRecordRequestInfo
{
    @NotNull(message = "Employee ID must not be null")
    @Positive(message = "Employee ID must be positive")
    private Long employeeId;

    @NotNull(message = "Task ID must not be null")
    @Positive(message = "Task ID must be positive")
    private Long taskId;

    @NotNull(message = "Start time must not be null")
    private LocalDateTime startTime;

    @NotNull(message = "End time must not be null")
    private LocalDateTime endTime;

    @Size(max = 500)
    private String workDescription;

    public CreateTimeRecordRequestInfo() {}

//    public CreateTimeRecordRequestInfo(
//            Long employeeId,
//            Long taskId,
//            LocalDateTime startTime,
//            LocalDateTime endTime,
//            String workDescription)
//    {
//        this.employeeId = employeeId;
//        this.taskId = taskId;
//        this.startTime = startTime;
//        this.endTime = endTime;
//        this.workDescription = workDescription;
//    }

    public Long getEmployeeId() {
        return employeeId;
    }
    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public Long getTaskId() {return taskId;}
    public void setTaskId(Long taskId) {this.taskId = taskId;}

    public LocalDateTime getStartTime() {return startTime;}
    public void setStartTime(LocalDateTime startTime) {this.startTime = startTime;}

    public LocalDateTime getEndTime() {return endTime;}
    public void setEndTime(LocalDateTime endTime) {this.endTime = endTime;}

    public void setWorkDescription(String workDescription) {this.workDescription = workDescription;}
    public String getWorkDescription() {return workDescription;}
}