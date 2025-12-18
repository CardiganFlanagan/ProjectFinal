package com.example.demo.Mapper;

import com.example.demo.Dto.TeamDto;
import com.example.demo.Models.Team;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TeamMapper {
    @Mapping(target = "dtoName",source = "name")
    TeamDto toDto(Team team);

    @Mapping(target = "name",source = "dtoName")
    Team toEntity(TeamDto teamDto);

    List<TeamDto> toDtoList(List<Team> teamList);
}
