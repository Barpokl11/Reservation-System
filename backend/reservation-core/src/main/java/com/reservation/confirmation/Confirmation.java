package com.reservation.confirmation;

import com.reservation.reservation.Reservation;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "confirmations")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Confirmation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @OneToOne
    @JoinColumn(name = "reservation_id", nullable = false)
    private Reservation reservation;

    @Column(name = "confirmation_code")
    private String confirmationCode;

    private Boolean confirmed;
    private Boolean cancelled;

    // Getters and setters
}
