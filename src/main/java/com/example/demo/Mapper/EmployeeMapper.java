package com.example.demo.Mapper;


import com.example.demo.Dto.EmployeeDto;
import com.example.demo.Models.Employee;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EmployeeMapper {
    @Mapping(target = "dtoName",source = "name")
    EmployeeDto toDto(Employee employee);

    @Mapping(target = "name",source = "dtoName")
    Employee toEntity(EmployeeDto employeeDto);

    List<EmployeeDto> toDtoList(List<Employee> employeeList);
}
