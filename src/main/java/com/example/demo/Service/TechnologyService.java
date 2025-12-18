package com.example.demo.Service;

import com.example.demo.Dto.TeamDto;
import com.example.demo.Dto.TechnologyDto;

import java.util.List;

public interface TechnologyService {
    List<TechnologyDto> getAll();
    TechnologyDto getById(Long id);
    TechnologyDto addTechnology(TechnologyDto technologyDto);
    TechnologyDto updateTechnology(Long id,TechnologyDto technologyDto);
    boolean deleteTechnology(Long id);
}
