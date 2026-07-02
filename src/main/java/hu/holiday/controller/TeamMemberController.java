package hu.holiday.controller;

import hu.holiday.entity.TeamMember;
import hu.holiday.service.TeamMemberService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/teammember/")
@Slf4j
public class TeamMemberController {

    private final TeamMemberService teamMemberService;
    public TeamMemberController(TeamMemberService teamMemberService){
        this.teamMemberService = teamMemberService;
    }

    /**
     * Összes csapattag lekérése
     */
    @GetMapping
    public ResponseEntity<List<TeamMember>> getAllTeamMembers(){
        log.info("GET /api/xcite/team-members - Összes csapattag");
        List<TeamMember> members = teamMemberService.getAllTeamMember();
        return ResponseEntity.ok(members);
    }
}
