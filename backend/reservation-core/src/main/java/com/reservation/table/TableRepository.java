package com.reservation.table;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;

@SuppressWarnings("NullableProblems")
public interface TableRepository extends CrudRepository<TableEntity, Long> {
    @Query("SELECT * FROM tables t where t.booked = 0 and t.seats = :seats and t.timetable_id = :timetable_id")
    List<TableEntity> findAvailableTable(@Param("seats") final Integer seats,
                                         @Param("timetable_id") final Long timetableId);
}
