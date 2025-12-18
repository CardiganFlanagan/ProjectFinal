package com.example.demo.Mapper;

import com.example.demo.Dto.TechnologyDto;
import com.example.demo.Models.Technology;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TechnologyMapper {
    @Mapping(target = "dtoCode",source = "code")
    TechnologyDto toDto(Technology technology);

    @Mapping(target = "code",source = "dtoCode")
    Technology toEntity(TechnologyDto technologyDto);

    List<TechnologyDto> toDtoList(List<Technology> technologyList);
}
