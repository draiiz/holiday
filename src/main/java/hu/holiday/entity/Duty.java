package hu.holiday.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "duty")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Duty {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @NotNull(message = "Hét szám kötelező!")
    @Min(value = 1, message = "Hét szám 1-52 között kell!")
    @Max(value = 52, message = "Hét szám 1-52 között kell!")
    @Column(nullable = false)
    private int weekNumber;

    @NotNull(message = "Év kötelező!")
    @Column(nullable = false)
    private int year;

    @NotNull(message = "Csapattag kötelező!")
    @ManyToOne(optional = false)
    @JoinColumn(name = "team_member_id", nullable = false)
    TeamMember teamMember;

    private boolean hasConflict;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
