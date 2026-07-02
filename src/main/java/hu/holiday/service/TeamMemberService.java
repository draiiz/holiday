package hu.holiday.service;

import hu.holiday.entity.TeamMember;
import hu.holiday.repository.TeamMemberRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class TeamMemberService {

    private TeamMemberRepository teamMemberRepository;
    public TeamMemberService (TeamMemberRepository teamMemberRepository){
        this.teamMemberRepository = teamMemberRepository;
    }
    /**
     * Összes csapattag lekérése
     */
    public List<TeamMember> getAllTeamMember() {
        log.debug("Összes csapattag lekérése");
        return teamMemberRepository.findAll();
    }
}
