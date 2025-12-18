package com.example.demo;

import com.example.demo.Dto.TechnologyDto;
import com.example.demo.Models.Technology;
import com.example.demo.Service.TechnologyService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Random;

@SpringBootTest
public class TechnologyServiceTest {
    @Autowired
    private TechnologyService technologyService;

    @Test
    void getAllTest(){
        List<TechnologyDto> list = technologyService.getAll();
        Assertions.assertNotNull(list);
        Assertions.assertNotEquals(0, list.size());
        for(TechnologyDto technologyDto : list){
            Assertions.assertNotNull(technologyDto);
            Assertions.assertNotNull(technologyDto.getId());
            Assertions.assertNotNull(technologyDto.getName());
            Assertions.assertNotNull(technologyDto.getDtoCode());
        }
    }
    @Test
    void getByIdTest(){
        List<TechnologyDto> all = technologyService.getAll();
        if(all.isEmpty()) return;
        Random random = new Random();
        Long id = all.get(random.nextInt(all.size())).getId();

        TechnologyDto technologyDto = technologyService.getById(id);
        Assertions.assertNotNull(technologyDto);
        Assertions.assertEquals(id, technologyDto.getId());
    }

    @Test
    void addTechnologyTest(){
        TechnologyDto technologyDto = new TechnologyDto();
        technologyDto.setDtoCode("PY");
        technologyDto.setName("Python");

        TechnologyDto created = technologyService.addTechnology(technologyDto);
        Assertions.assertNotNull(created);
        Assertions.assertNotNull(created.getId());
        Assertions.assertEquals(technologyDto.getName(), created.getName());
        Assertions.assertEquals(technologyDto.getDtoCode(), created.getDtoCode());

        TechnologyDto found = technologyService.getById(created.getId());
        Assertions.assertEquals(found.getName(), created.getName());
    }
    @Test
    void updateTechnologyTest(){
        TechnologyDto technologyDto = new TechnologyDto();
        technologyDto.setDtoCode("PY");
        technologyDto.setName("Python");

        TechnologyDto created = technologyService.addTechnology(technologyDto);
        TechnologyDto update = new TechnologyDto();
        update.setDtoCode("JS");
        update.setName("JavaScript");

        TechnologyDto updated = technologyService.updateTechnology(created.getId(), update);
        Assertions.assertNotNull(updated);
        Assertions.assertEquals("JS",updated.getDtoCode());
        Assertions.assertEquals("JavaScript",updated.getName());
        TechnologyDto found = technologyService.getById(created.getId());
        Assertions.assertEquals(found.getName(), "JavaScript");
    }

    @Test
    void deleteTechnologyTest(){
        TechnologyDto technologyDto = new TechnologyDto();
        technologyDto.setDtoCode("PY");
        technologyDto.setName("Python");
        TechnologyDto created= technologyService.addTechnology(technologyDto);
        Long id = created.getId();
        Assertions.assertNotNull(id);
        boolean deleted = technologyService.deleteTechnology(id);
        Assertions.assertTrue(deleted);
        Assertions.assertThrows(
                RuntimeException.class,
                () -> technologyService.getById(id)
        );
    }
}
