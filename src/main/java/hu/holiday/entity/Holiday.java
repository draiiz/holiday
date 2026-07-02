package hu.holiday.entity;

import hu.holiday.State;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "holiday")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Holiday {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  Long id;

   @NotNull(message = "Kezdési dátum kötelező!")
   @Column(nullable = false)
   private LocalDate startHoliday;

   @NotNull(message = "Végzési dátum kötelező!")
   @Column(nullable = false)
   private LocalDate endHoliday;

   @NotBlank(message = "Indoklás kötelező!")
   @Size(min = 5, max = 500, message = "Az indoklás 5-500 karakter között legyen!")
   @Column(nullable = false)
   private String justify;

   @NotNull(message = "Státusz kötelező!")
   @Enumerated(EnumType.STRING)
   @Column(nullable = false)
   private State state;

   @NotNull(message = "Csapattag kötelező!")
   @ManyToOne(optional = false)
   @JoinColumn(name = "team_member_id", nullable = false)
   TeamMember teamMember;
}
