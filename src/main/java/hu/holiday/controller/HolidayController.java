package hu.holiday.controller;

import hu.holiday.entity.Holiday;
import hu.holiday.service.HolidayService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/holiday/")
@Slf4j
public class HolidayController {

    private final HolidayService holidayService;
    public HolidayController(HolidayService holidayService){
        this.holidayService = holidayService;
    }

    /**
     * Új szabadság kérelem
     */
    @PostMapping
    public ResponseEntity<Holiday> createHoliday(@Valid @RequestBody Holiday holiday){
        log.info("POST /api/xcite/holidays - Új szabadság kérelem: {}",
                holiday.getTeamMember().getName());

        Holiday created = holidayService.addHoliday(holiday);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    /**
     * Összes szabadság lekérése
     */
    @GetMapping
    public ResponseEntity<List<Holiday>> getAllHolidays() {
        log.info("GET /api/xcite/holidays - Összes szabadság");
        List<Holiday> holidays = holidayService.getAllHoliday();
        return ResponseEntity.ok(holidays);
    }

    /**
     * Szabadság frissítése
     */
    @PutMapping("/{id}")
    public ResponseEntity<Holiday> updateHoliday(
            @PathVariable Long id,
            @Valid @RequestBody Holiday holiday){

        log.info("PUT /api/xcite/holidays/{} - Szabadság frissítése", id);

        Holiday updated = holidayService.updateHoliday(holiday, id);
        return ResponseEntity.ok(updated);
    }
}
