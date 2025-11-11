package com.reservation.cancellation;

import com.reservation.confirmation.Confirmation;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "cancellations")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Cancellation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @OneToOne
    @JoinColumn(name = "confirmation_id", nullable = false)
    private Confirmation confirmation;

    private Boolean confirmed;

    // Getters and setters
}
