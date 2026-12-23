package ru.code.tasktracker.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDateTime;

public class GetTimeRecordsPeriodRequestInfo
{
    @NotNull(message = "Employee ID must not be null")
    @Positive(message = "Employee ID must be positive")
    private Long employeeId;

    @NotNull(message = "Start date must not be null")
    private LocalDateTime startDate;

    @NotNull(message = "End date must not be null")
    private LocalDateTime endDate;

    public GetTimeRecordsPeriodRequestInfo() {}

    public Long getEmployeeId() {
        return employeeId;
    }
    public void setEmployeeId(Long employeeId) {this.employeeId = employeeId;}

    public LocalDateTime getStartDate() {
        return startDate;
    }
    public void setStartDate(LocalDateTime startDate) {this.startDate = startDate;}

    public LocalDateTime getEndDate() {
        return endDate;
    }
    public void setEndDate(LocalDateTime endDate) {this.endDate = endDate;}
}