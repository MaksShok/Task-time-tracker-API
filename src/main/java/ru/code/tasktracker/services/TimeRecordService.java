package ru.code.tasktracker.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.code.tasktracker.dto.CreateTimeRecordRequestInfo;
import ru.code.tasktracker.exception.ObjectProcessingException;
import ru.code.tasktracker.models.timerecord.TimeRecord;
import ru.code.tasktracker.repository.TimeRecordRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TimeRecordService
{
    private final TaskService taskService;
    private final TimeRecordRepository repository;

    public TimeRecordService(TaskService taskService, TimeRecordRepository repository)
    {
        this.taskService = taskService;
        this.repository = repository;
    }

    @Transactional()
    public TimeRecord createTimeRecord(CreateTimeRecordRequestInfo requestInfo)
    {
        var task = taskService.getTaskById(requestInfo.getTaskId());

        var startDateTime = requestInfo.getStartTime();
        var endDateTime = requestInfo.getEndTime();
        if (startDateTime.isAfter(endDateTime))
        {
            throw new IllegalArgumentException("Invalid time-record range");
        }

        var record = new TimeRecord(
                task,
                requestInfo.getEmployeeId(),
                startDateTime,
                endDateTime,
                requestInfo.getWorkDescription()
        );

        repository.save(record);

        if (record.getId() == null)
            throw new ObjectProcessingException("Time record id was not generated");

        return record;
    }

    @Transactional()
    public List<TimeRecord> getTimeRecordsByPeriod(Long employeeId,
            LocalDateTime startDateTime, LocalDateTime endDateTime)
    {
        if (startDateTime.isAfter(endDateTime))
        {
            throw new IllegalArgumentException("Invalid time-record range");
        }

        return repository.findTimeRecordsByEmployeeAndPeriod(employeeId, startDateTime, endDateTime);
    }
}