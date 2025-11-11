package com.reservation.timetable;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Optional;

public interface TimetableRepository extends CrudRepository<Timetable, Long> {
    @Query(value = "SELECT * FROM TIMETABLES t where t.date = :date and t.time = :time and t.open_flag = 1")
    Optional<Timetable> findTimetableByDateAndTime(@Param("date") final LocalDate date, @Param("time") final LocalTime time);
}
