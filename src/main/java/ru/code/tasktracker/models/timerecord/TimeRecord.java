
package ru.code.tasktracker.models.timerecord;

import jakarta.persistence.*;
import ru.code.tasktracker.models.task.Task;
import java.time.LocalDateTime;

@Entity
@Table(name = "time_records")
public class TimeRecord
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "employee_id", nullable = false)
    private Long employeeId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "task_id", nullable = false)
    private Task task;

    @Column(name = "start_date_time", nullable = false)
    private LocalDateTime startDateTime;

    @Column(name = "end_date_time")
    private LocalDateTime endDateTime;

    @Column(name = "work_description")
    private String workDescription;

    protected TimeRecord() {}

    public TimeRecord(Task task, Long employeeId, LocalDateTime startDateTime,
                      LocalDateTime endDateTime, String workDescription)
    {
        this.task = task;
        this.employeeId = employeeId;
        this.startDateTime = startDateTime;
        this.endDateTime = endDateTime;
        this.workDescription = workDescription;
    }

    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}

    public Long getEmployeeId() {return employeeId;}
    public void setEmployeeId(Long employeeId) {this.employeeId = employeeId;}

    public Task getTask() {return task;}
    public void setTask(Task task) {this.task = task;}

    public LocalDateTime getStartDateTime() {
        return startDateTime;
    }
    public void setStartDateTime(LocalDateTime startDateTime) {
        this.startDateTime = startDateTime;
    }

    public LocalDateTime getEndDateTime() {
        return endDateTime;
    }
    public void setEndDateTime(LocalDateTime endDateTime) {
        this.endDateTime = endDateTime;
    }

    public String getWorkDescription() {
        return workDescription;
    }
    public void setWorkDescription(String workDescription) {
        this.workDescription = workDescription;
    }
}
