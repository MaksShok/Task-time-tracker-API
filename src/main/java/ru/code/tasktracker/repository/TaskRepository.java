package ru.code.tasktracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.code.tasktracker.models.task.Task;

public interface TaskRepository extends JpaRepository<Task, Long>
{

}
