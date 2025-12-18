package com.example.demo.Service;

import com.example.demo.Dto.TeamDto;

import java.util.List;

public interface TeamService {
    List<TeamDto> getAll();
    TeamDto getById(Long id);
    TeamDto addTeam(TeamDto teamDto);
    TeamDto updateTeam(Long id,TeamDto teamDto);
    boolean deleteTeam(Long id);
}
