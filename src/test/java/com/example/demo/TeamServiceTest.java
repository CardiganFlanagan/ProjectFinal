package com.example.demo;

import com.example.demo.Dto.TeamDto;
import com.example.demo.Service.TeamService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Random;

@SpringBootTest
public class TeamServiceTest {
    @Autowired
    private TeamService teamService;

    @Test
    void getAllTest(){
        List<TeamDto> list = teamService.getAll();
        Assertions.assertNotNull(list);
        Assertions.assertNotEquals(0, list.size());
        for(TeamDto teamDto : list){
            Assertions.assertNotNull(teamDto);
            Assertions.assertNotNull(teamDto.getId());
            Assertions.assertNotNull(teamDto.getDtoName());
        }
    }
    @Test
    void getByIdTest(){
        List<TeamDto> list = teamService.getAll();
        if(list.isEmpty()) return;
        Random random = new Random();
        Long id = list.get(random.nextInt(list.size())).getId();
        TeamDto teamDto = teamService.getById(id);
        Assertions.assertNotNull(teamDto);
        Assertions.assertEquals(id, teamDto.getId());
    }

    @Test
    void addTeamTest(){
        TeamDto teamDto = new TeamDto();
        teamDto.setDtoName("test");
        TeamDto created= teamService.addTeam(teamDto);
        Assertions.assertNotNull(created);
        Assertions.assertNotNull(created.getId());
        Assertions.assertEquals(teamDto.getDtoName(), created.getDtoName());
        TeamDto found = teamService.getById(created.getId());
        Assertions.assertEquals(found.getDtoName(), created.getDtoName());
    }

    @Test
    void updateTeamTest(){
        TeamDto teamDto = new TeamDto();
        teamDto.setDtoName("test");
        TeamDto created= teamService.addTeam(teamDto);
        TeamDto update= new TeamDto();
        update.setDtoName("updated");
        TeamDto updated = teamService.updateTeam(created.getId(), update);
        Assertions.assertNotNull(updated);
        Assertions.assertEquals("updated", updated.getDtoName());
        TeamDto found = teamService.getById(created.getId());
        Assertions.assertEquals("updated", found.getDtoName());
    }

    @Test
    void deleteTeamTest(){
        TeamDto teamDto = new TeamDto();
        teamDto.setDtoName("test");
        TeamDto created= teamService.addTeam(teamDto);

        Long id = created.getId();
        Assertions.assertNotNull(id);

        boolean deleted = teamService.deleteTeam(id);
        Assertions.assertTrue(deleted);
        Assertions.assertThrows(
                RuntimeException.class,
                () -> teamService.getById(id)
        );
    }
}
