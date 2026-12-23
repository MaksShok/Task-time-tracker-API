package ru.code.tasktracker.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.code.tasktracker.dto.CreateTaskRequestInfo;
import ru.code.tasktracker.exception.ObjectProcessingException;
import ru.code.tasktracker.models.task.Task;
import ru.code.tasktracker.models.task.TaskStatus;
import ru.code.tasktracker.repository.TaskRepository;

@Service
public class TaskService
{
    private final TaskRepository repository;

    public TaskService(TaskRepository repository)
    {
        this.repository = repository;
    }

    @Transactional
    public Task createTask(CreateTaskRequestInfo taskInfo)
    {
        var task = new Task(taskInfo.getName(), taskInfo.getDescription());
        repository.save(task);

        if (task.getId() == null)
            throw new ObjectProcessingException("Task id was not generated");

        return task;
    }

    @Transactional(readOnly = true)
    public Task getTaskById(long id)
    {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Task not found: " + id));
    }

    @Transactional
    public Task updateTaskStatus(long id, TaskStatus status)
    {
        if (status == null)
            throw new IllegalArgumentException("Invalid status");

        var task = getTaskById(id);

        task.setStatus(status);

        return task;
    }

    @Transactional(readOnly = true)
    public Boolean isTaskExists(long id)
    {
        return repository.existsById(id);
    }
}
