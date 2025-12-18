package com.example.demo.Service.Impl;

import com.example.demo.Dto.TechnologyDto;
import com.example.demo.Mapper.TechnologyMapper;
import com.example.demo.Models.Technology;
import com.example.demo.Repository.TechnologyRepository;
import com.example.demo.Service.TechnologyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TechnologyServiceImpl implements TechnologyService {
    private final TechnologyMapper technologyMapper;
    private final TechnologyRepository technologyRepository;

    @Override
    public List<TechnologyDto> getAll() {
        return technologyMapper.toDtoList(technologyRepository.findAll());
    }

    @Override
    public TechnologyDto getById(Long id) {
        return technologyMapper.toDto(technologyRepository.findById(id).orElseThrow());
    }

    @Override
    public TechnologyDto addTechnology(TechnologyDto technologyDto) {
        Technology technology = technologyMapper.toEntity(technologyDto);
        Technology saved = technologyRepository.save(technology);
        return technologyMapper.toDto(saved);
    }

    @Override
    public TechnologyDto updateTechnology(Long id, TechnologyDto technologyDto) {
        Technology technology = technologyMapper.toEntity(technologyDto);
        technology.setId(id);
        technology.setCode(technologyDto.getDtoCode());
        technology.setName(technologyDto.getName());
        Technology updated = technologyRepository.save(technology);
        return technologyMapper.toDto(updated);
    }
    @Override
    public boolean deleteTechnology(Long id) {
        if(!technologyRepository.existsById(id)) {
            return false;
        }
        technologyRepository.deleteById(id);
        return true;
    }
}
