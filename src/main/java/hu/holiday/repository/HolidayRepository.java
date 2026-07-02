package hu.holiday.repository;

import hu.holiday.entity.Holiday;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface HolidayRepository extends JpaRepository<Holiday, Long> {

    @Query("SELECT COUNT(h) > 0 FROM Holiday h WHERE h.teamMember.id = :memberId " +
            "AND h.state != hu.xcite.holiday.State.REJECTED " +
            "AND :newStart <= h.endHoliday AND :newEnd >= h.startHoliday")
    boolean hasOverlappingHoliday(@Param("memberId") Long memberId,
                                  @Param("newStart") LocalDate newStart,
                                  @Param("newEnd") LocalDate newEnd);

}
