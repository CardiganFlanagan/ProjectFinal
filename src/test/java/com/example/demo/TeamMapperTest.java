package com.example.demo;

import com.example.demo.Dto.TeamDto;
import com.example.demo.Mapper.TeamMapper;
import com.example.demo.Models.Team;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class TeamMapperTest {
    @Autowired
    private TeamMapper teamMapper;
    @Test
    void convertEntityToDtoTest() {
        Team team = new Team();
        team.setId(1L);
        team.setName("IT");
        TeamDto teamDto=teamMapper.toDto(team);

        Assertions.assertNotNull(teamDto);
        Assertions.assertEquals(team.getId(), teamDto.getId());
        Assertions.assertEquals(team.getName(),teamDto.getDtoName());
    }
    @Test
    void convertDtoToEntityTest() {
        TeamDto teamDto = new TeamDto(2l,"Finance");
        Team team=teamMapper.toEntity(teamDto);

        Assertions.assertNotNull(team);
        Assertions.assertEquals(teamDto.getId(),team.getId());
        Assertions.assertEquals(teamDto.getDtoName(),team.getName());
    }
}
