package ru.code.tasktracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ru.code.tasktracker.models.timerecord.TimeRecord;

import java.time.LocalDateTime;
import java.util.List;

public interface TimeRecordRepository extends JpaRepository<TimeRecord, Long>
{
    @Query("""
            select tr from time_records tr
            where tr.employeeId =: employeeId
                and tr.startDateTime >= startDateTime
                and tr.endDateTime <= endDateTime
            """)
    List<TimeRecord> findTimeRecordsByEmployeeAndPeriod(
            @Param("employeeId") Long employeeId,
            @Param("startDateTime") LocalDateTime startDateTime,
            @Param("endDateTime") LocalDateTime endDateTime
    );
}
