package hu.holiday.service;


import hu.holiday.State;
import hu.holiday.entity.Holiday;
import hu.holiday.entity.TeamMember;
import hu.holiday.repository.HolidayRepository;
import hu.holiday.repository.TeamMemberRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.time.temporal.IsoFields;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Slf4j
public class DutyService {

    private TeamMemberRepository teamMemberRepository;
    private HolidayRepository holidayRepository;

    public DutyService(HolidayRepository holidayRepository, TeamMemberRepository teamMemberRepository){
        this.teamMemberRepository = teamMemberRepository;
        this.holidayRepository = holidayRepository;
    }

    /**
     * Ügyeleti naptár generálása
     */
    @Transactional(readOnly = true)
    public List<Map<String, Object>> generateAndGetOnCallCalendar() {
        log.info("Ügyeleti naptár generálása");

        List<Map<String, Object>> calendar = new ArrayList<>();
        List<TeamMember> members = teamMemberRepository.findAll();
        List<Holiday> holidays = holidayRepository.findAll();

        if (members.isEmpty()) {
            log.warn("Nincsenek csapattag!");
            return calendar;
        }

        for (int week = 1; week <= 52; week++) {
            int memberIndex = (week - 1) % members.size();
            TeamMember assignedMember = members.get(memberIndex);

            boolean hasConflict = checkConflictForWeek(assignedMember, week, holidays);

            Map<String, Object> weekData = new HashMap<>();
            weekData.put("weekNumber", week);
            weekData.put("teamMember", assignedMember);
            weekData.put("teamMemberName", assignedMember.getName());
            weekData.put("hasConflict", hasConflict);

            calendar.add(weekData);

            log.debug("Hét {}: {} - Konfliktus: {}", week, assignedMember.getName(), hasConflict);
        }

        log.info("Ügyeleti naptár generálva: {} hét", calendar.size());
        return calendar;
    }

    /**
     * Konfliktus ellenőrzés egy adott hétre
     */
    private boolean checkConflictForWeek(TeamMember member, int weekNumber, List<Holiday> holidays) {
        for (Holiday h : holidays) {
            if (h.getTeamMember() != null &&
                    h.getTeamMember().getId().equals(member.getId()) &&
                    h.getState() == State.APPROVED) {

                // Kiszámoljuk, hogy a szabadság mettől meddig tart naptári hetekben kifejezve
                int startWeek = h.getStartHoliday().get(IsoFields.WEEK_OF_WEEK_BASED_YEAR);
                int endWeek = h.getEndHoliday().get(IsoFields.WEEK_OF_WEEK_BASED_YEAR);

                // Ha az aktuális ügyeleti hét beleesik a szabadság hetei közé, ütközés van
                if (weekNumber >= startWeek && weekNumber <= endWeek) {
                    log.debug("Konfliktus talált: {} - {}", member.getName(), weekNumber);
                    return true;
                }
            }
        }
        return false;
    }
}