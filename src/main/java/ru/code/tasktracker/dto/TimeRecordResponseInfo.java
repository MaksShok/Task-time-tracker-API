package ru.code.tasktracker.dto;

import java.time.LocalDateTime;

public class TimeRecordResponseInfo
{
    private Long id;
    private Long employeeId;
    private Long taskId;
    private LocalDateTime startDateTime;
    private LocalDateTime endDateTime;
    private String workDescription;

    public TimeRecordResponseInfo(Long id, Long employeeId, Long taskId, LocalDateTime startDateTime, LocalDateTime endDateTime, String workDescription) {
        this.id = id;
        this.employeeId = employeeId;
        this.taskId = taskId;
        this.startDateTime = startDateTime;
        this.endDateTime = endDateTime;
        this.workDescription = workDescription;
    }

    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}

    public Long getEmployeeId() {return employeeId;}
    public void setEmployeeId(Long employeeId) {this.employeeId = employeeId;}

    public Long getTaskId() {return taskId;}
    public void setTaskId(Long taskId) {this.taskId = taskId;}

    public LocalDateTime getStartDateTime() {return startDateTime;}
    public void setStartDateTime(LocalDateTime startDateTime) {this.startDateTime = startDateTime;}

    public LocalDateTime getEndDateTime() {return endDateTime;}
    public void setEndDateTime(LocalDateTime endDateTime) {this.endDateTime = endDateTime;}

    public String getWorkDescription() {return workDescription;}
    public void setWorkDescription(String workDescription) {this.workDescription = workDescription;}
}
