package com.example.demo.Service.Impl;

import com.example.demo.Dto.TeamDto;
import com.example.demo.Mapper.TeamMapper;
import com.example.demo.Models.Team;
import com.example.demo.Repository.TeamRepository;
import com.example.demo.Service.TeamService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TeamServiceImpl implements TeamService {
    private final TeamMapper teamMapper;
    private final TeamRepository teamRepository;

    @Override
    public List<TeamDto> getAll(){return teamMapper.toDtoList(teamRepository.findAll());}

    @Override
    public TeamDto getById(Long id){
        return teamMapper.toDto(teamRepository.findById(id).orElseThrow());
    }

    @Override
    public TeamDto addTeam(TeamDto teamDto){
        Team team = teamMapper.toEntity(teamDto);
        Team saved = teamRepository.save(team);
        return teamMapper.toDto(saved);
    }
    @Override
    public TeamDto updateTeam(Long id, TeamDto teamDto){
        Team team = teamMapper.toEntity(teamDto);
        team.setId(id);
        team.setName(teamDto.getDtoName());
        Team updated = teamRepository.save(team);
        return teamMapper.toDto(updated);
    }

    @Override
    public boolean deleteTeam(Long id){
        if(!teamRepository.existsById(id)){
            return false;
        }
        teamRepository.deleteById(id);
        return true;
    }
}
