package com.example.demo;

import com.example.demo.Dto.TechnologyDto;
import com.example.demo.Mapper.TechnologyMapper;
import com.example.demo.Models.Technology;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class TechnologyMapperTest {
    @Autowired
    private TechnologyMapper technologyMapper;

    @Test
    void convertEntityToDtoTest(){
        Technology technology = new Technology(1L,"JAVA","JAVA Programming");
        TechnologyDto technologyDto = technologyMapper.toDto(technology);

        Assertions.assertNotNull(technologyDto);
        Assertions.assertEquals(technology.getId(),technologyDto.getId());
        Assertions.assertEquals(technology.getCode(),technologyDto.getDtoCode());
        Assertions.assertEquals(technology.getName(),technologyDto.getName());
    }

    @Test
    void convertDtoToEntityTest(){
        TechnologyDto technologyDto = new TechnologyDto(2L,"PHP","PHP Programming");

        Technology technology = technologyMapper.toEntity(technologyDto);

        Assertions.assertNotNull(technology);
        Assertions.assertEquals(technologyDto.getId(),technology.getId());
        Assertions.assertEquals(technologyDto.getDtoCode(),technology.getCode());
        Assertions.assertEquals(technologyDto.getName(),technology.getName());
    }
}
