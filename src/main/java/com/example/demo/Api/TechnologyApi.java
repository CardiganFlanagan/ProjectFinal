package com.example.demo.Api;


import com.example.demo.Dto.TechnologyDto;
import com.example.demo.Models.Technology;
import com.example.demo.Service.TechnologyService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/technology")
public class TechnologyApi {
    @Autowired
    private TechnologyService technologyService;

    @GetMapping("/all")
    public ResponseEntity<?> getAll(){
        return new ResponseEntity<>(technologyService.getAll(), HttpStatus.OK);
    }

    @GetMapping("/find/{id}")
    public ResponseEntity<?> getById(@PathVariable(name = "id") Long id){
        return new ResponseEntity<>(technologyService.getById(id), HttpStatus.OK);
    }
    @PostMapping("/add")
    public ResponseEntity<?> addTechnology(@RequestBody TechnologyDto technologyDto){
        technologyService.addTechnology(technologyDto);
        return new ResponseEntity<>(HttpStatus.OK);
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateTechnology(@PathVariable(name = "id") Long id,
                                              @RequestBody TechnologyDto technologyDto){
        technologyService.updateTechnology(id, technologyDto);
        return new ResponseEntity<>(HttpStatus.OK);
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteTechnology(@PathVariable(name = "id") Long id){
        if(technologyService.deleteTechnology(id)==true){
            return new ResponseEntity<>(HttpStatus.OK);
        }else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
