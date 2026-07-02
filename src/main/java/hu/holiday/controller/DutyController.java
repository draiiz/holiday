package hu.holiday.controller;

import hu.holiday.service.DutyService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("api/duty")
@Slf4j
public class DutyController {

    private final DutyService dutyService;
    public DutyController(DutyService dutyService){
        this.dutyService = dutyService;
    }

    /**
     * Ügyeleti naptár lekérése
     */
    @GetMapping("/schedule")
    public ResponseEntity<List<Map<String, Object>>> getOnCallSchedule(){
        log.info("GET /api/xcite/duties/schedule - Ügyeleti naptár");
        List<Map<String, Object>> schedule = dutyService.generateAndGetOnCallCalendar();
        return ResponseEntity.ok(schedule);
    }
}
