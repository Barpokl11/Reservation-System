package com.reservation.reservation;

import com.reservation.dto.CreateReservationFormDTO;
import com.reservation.orderer.Orderer;
import com.reservation.orderer.OrdererRepository;
import com.reservation.table.TableEntity;
import com.reservation.table.TableRepository;
import com.reservation.timetable.Timetable;
import com.reservation.timetable.TimetableRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final OrdererRepository ordererRepository;
    private final TimetableRepository timetableRepository;
    private final TableRepository tableRepository;

    public ReservationService(ReservationRepository reservationRepository,
                              OrdererRepository ordererRepository,
                              TableRepository tableRepository,
                              TimetableRepository timetableRepository) {
        this.reservationRepository = reservationRepository;
        this.ordererRepository = ordererRepository;
        this.timetableRepository = timetableRepository;
        this.tableRepository = tableRepository;
    }

    public Reservation createReservation(CreateReservationFormDTO dto) {
        Orderer orderer = ordererRepository.findByEmail(dto.email())
                .orElseGet(() -> createNewOrderer(dto));

        Timetable timetable = timetableRepository.findTimetableByDateAndTime(dto.date(), dto.startTime())
                .orElseThrow(() -> new IllegalArgumentException("Brak dostępnego harmonogramu dla podanej daty i godziny."));

        updateTimetableSlots(timetable, dto.peopleCount());

        TableEntity table = findAndBookAvailableTable(dto.peopleCount(), timetable.getId())
                .orElseThrow(() -> new IllegalStateException("Brak dostępnych stolików dla podanej liczby osób."));

        Reservation reservation = buildReservation(dto, orderer, table);
        return reservationRepository.save(reservation);
    }
    private Orderer createNewOrderer(CreateReservationFormDTO dto) {
        Orderer newOrderer = new Orderer();
        newOrderer.setName(dto.ordererName());
        newOrderer.setSurname(dto.ordererSurname());
        newOrderer.setEmail(dto.email());
        newOrderer.setPhoneNumber(dto.phoneNumber());
        return ordererRepository.save(newOrderer);
    }

    private void updateTimetableSlots(Timetable timetable, int peopleCount) {
        int updatedSlots = timetable.getSlots() - peopleCount;
        if (updatedSlots < 0) {
            throw new IllegalStateException("Brak wystarczającej liczby miejsc w danym przedziale czasowym.");
        }
        timetable.setSlots(updatedSlots);
        timetableRepository.save(timetable);
    }

    private Optional<TableEntity> findAndBookAvailableTable(int peopleCount, Long timetableId) {
        return tableRepository.findAvailableTable(peopleCount, timetableId)
                .stream()
                .findFirst()
                .map(table -> {
                    table.setBooked(true);
                    tableRepository.save(table);
                    return table;
                });
    }

    private Reservation buildReservation(CreateReservationFormDTO dto, Orderer orderer, TableEntity table) {
        Reservation reservation = new Reservation();
        reservation.setOrderer(orderer);
        reservation.setTable(table);
        reservation.setDate(dto.date());
        reservation.setStartTime(dto.startTime());
        reservation.setDurationMinutes(dto.durationMinutes());
        reservation.setPeopleCount(dto.peopleCount());
        return reservation;
    }

}
