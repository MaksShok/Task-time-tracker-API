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
    SELECT tr FROM TimeRecord tr
    WHERE tr.employeeId = :employeeId
        AND tr.startDateTime >= :startDateTime
        AND tr.endDateTime <= :endDateTime
    """)
    List<TimeRecord> findTimeRecordsByEmployeeAndPeriod(
            @Param("employeeId") Long employeeId,
            @Param("startDateTime") LocalDateTime startDateTime,
            @Param("endDateTime") LocalDateTime endDateTime
    );
}
