package com.example.demo;

import com.example.demo.Dto.EmployeeDto;
import com.example.demo.Mapper.EmployeeMapper;
import com.example.demo.Models.Employee;
import com.example.demo.Models.Permission;
import com.example.demo.Models.Team;
import com.example.demo.Models.Technology;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.HashSet;
import java.util.List;
import java.util.Set;


@SpringBootTest
public class EmployeeMapperTest {
    @Autowired
    private EmployeeMapper employeeMapper;

    @Test
    void convertEntityToDtoTest() {
        Team team = new Team();
        team.setId(1L);
        team.setName("IT");

        Technology technology1 = new Technology(1L,"JAVA","JAVA");
        Technology technology2 = new Technology(2L,"PHP","PHP");
        Set<Technology> technologies = Set.of(technology1,technology2);
        Permission permission1= new Permission(1L,"USER");
        Permission permission2= new Permission(2L,"ADMIN");
        List<Permission> permissionList= List.of(permission1,permission2);

        Employee employee = new Employee(1L,"Dan",20,"dan@gmail.com","123","USER",team,technologies,permissionList);
        EmployeeDto employeeDto = employeeMapper.toDto(employee);

        Assertions.assertNotNull(employeeDto);
        Assertions.assertNotNull(employeeDto.getId());
        Assertions.assertNotNull(employeeDto.getDtoName());
        Assertions.assertNotNull(employeeDto.getAge());
        Assertions.assertNotNull(employeeDto.getEmail());
        Assertions.assertNotNull(employeeDto.getPassword());
        Assertions.assertNotNull(employeeDto.getTeam());
        Assertions.assertNotNull(employeeDto.getTechnologies());

        Assertions.assertEquals(employee.getId(), employeeDto.getId());
        Assertions.assertEquals(employee.getName(), employeeDto.getDtoName());
        Assertions.assertEquals(employee.getAge(), employeeDto.getAge());
        Assertions.assertEquals(employee.getEmail(), employeeDto.getEmail());
        Assertions.assertEquals(employee.getPassword(), employeeDto.getPassword());
        Assertions.assertEquals(employee.getTeam(), employeeDto.getTeam());
        Assertions.assertEquals(employee.getTechnologies(), employeeDto.getTechnologies());
    }

    @Test
    void convertDtoToEntityTest() {
        Team team = new Team();
        team.setId(1L);
        team.setName("IT");

        Technology technology1 = new Technology(1L,"JAVA","JAVA");
        Technology technology2 = new Technology(2L,"PHP","PHP");
        Set<Technology>technologies = Set.of(technology1,technology2);

        EmployeeDto employeeDto = new EmployeeDto(1L,"Dan",21,"dan@gmail.com","123",team,technologies);
        Employee employee = employeeMapper.toEntity(employeeDto);

        Assertions.assertNotNull(employee);
        Assertions.assertNotNull(employee.getId());
        Assertions.assertNotNull(employee.getName());
        Assertions.assertNotNull(employee.getAge());
        Assertions.assertNotNull(employee.getEmail());
        Assertions.assertNotNull(employee.getPassword());
        Assertions.assertNotNull(employee.getTeam());
        Assertions.assertNotNull(employee.getTechnologies());

        Assertions.assertEquals(employee.getId(), employeeDto.getId());
        Assertions.assertEquals(employee.getName(), employeeDto.getDtoName());
        Assertions.assertEquals(employee.getAge(), employeeDto.getAge());
        Assertions.assertEquals(employee.getEmail(), employeeDto.getEmail());
        Assertions.assertEquals(employee.getPassword(), employeeDto.getPassword());
        Assertions.assertEquals(employee.getTeam(), employeeDto.getTeam());
        Assertions.assertEquals(employee.getTechnologies(), employeeDto.getTechnologies());
    }
}
