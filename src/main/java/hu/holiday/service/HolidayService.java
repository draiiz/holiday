package hu.holiday.service;

import hu.holiday.State;
import hu.holiday.entity.Holiday;
import hu.holiday.exception.HolidayException;
import hu.holiday.repository.HolidayRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Slf4j
public class HolidayService {

    private HolidayRepository holidayRepository;
    public HolidayService(HolidayRepository holidayRepository){
        this.holidayRepository = holidayRepository;
    }

    @Transactional
    public Holiday addHoliday(Holiday holiday) {
        log.info("Szabadság hozzáadása: {} [{}...{}]",
                holiday.getTeamMember().getName(),
                holiday.getStartHoliday(),
                holiday.getEndHoliday());

        boolean hasOverlap = holidayRepository.hasOverlappingHoliday(
                holiday.getTeamMember().getId(),
                holiday.getStartHoliday(),
                holiday.getEndHoliday()
        );
        if (hasOverlap) {
            log.warn("Szabadság ütközés: {} - {}",
                    holiday.getStartHoliday(), holiday.getEndHoliday());
            throw new HolidayException(
                    "Szabadság ütközés! Már van kijelölt szabadság: " +
                            holiday.getStartHoliday() + " - " + holiday.getEndHoliday()
            );
        }
        holiday.setState(State.PENDING);
        Holiday saved = holidayRepository.save(holiday);
        log.info("Szabadság sikeresen mentve. ID: {}", saved.getId());
        return saved;
    }

    public List<Holiday> getAllHoliday(){
        return holidayRepository.findAll();
    }

    @Transactional
    public Holiday updateHoliday(Holiday holiday, Long id){
        log.info("Szabadság frissítése. ID: {}", id);

        return holidayRepository.findById(id).map(existingHoliday -> {

            if (!existingHoliday.getStartHoliday().equals(holiday.getStartHoliday()) ||
                    !existingHoliday.getEndHoliday().equals(holiday.getEndHoliday())) {

                boolean hasOverlap = holidayRepository.hasOverlappingHoliday(
                        holiday.getTeamMember().getId(),
                        holiday.getStartHoliday(),
                        holiday.getEndHoliday()
                );

                if (hasOverlap) {
                    log.warn("Szabadság ütközés frissítéskor: {}", holiday.getStartHoliday());
                    throw new HolidayException("Az új időszakban ütközés van!");
                }
            }

            existingHoliday.setState(holiday.getState());
            existingHoliday.setStartHoliday(holiday.getStartHoliday());
            existingHoliday.setEndHoliday(holiday.getEndHoliday());
            existingHoliday.setJustify(holiday.getJustify());

            Holiday updated = holidayRepository.save(existingHoliday);
            log.info("Szabadság sikeresen frissítve. ID: {}", id);
            return updated;
        }).orElseThrow(() -> {
            log.error("Szabadság nem található. ID: {}", id);
            return new HolidayException("Szabadság nem található az ID-vel: " + id);

        });
    }
}
