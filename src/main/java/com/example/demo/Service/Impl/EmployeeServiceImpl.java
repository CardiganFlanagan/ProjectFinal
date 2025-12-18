package com.example.demo.Service.Impl;

import com.example.demo.Dto.EmployeeDto;
import com.example.demo.Mapper.EmployeeMapper;
import com.example.demo.Models.Employee;
import com.example.demo.Repository.EmployeeRepository;
import com.example.demo.Service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {
    private final EmployeeMapper employeeMapper;
    private final EmployeeRepository employeeRepository;

    @Override
    public List<EmployeeDto> getAll(){return employeeMapper.toDtoList(employeeRepository.findAll());}

    @Override
    public EmployeeDto getById(Long id){
        return employeeRepository.findById(id)
                .map(employeeMapper::toDto)
                .orElse(null);
    }

    @Override
    public EmployeeDto addEmployee(EmployeeDto employeeDto){
        Employee employee = employeeMapper.toEntity(employeeDto);
        Employee savedEmployee = employeeRepository.save(employee);
        return employeeMapper.toDto(savedEmployee);
    }

    @Override
    public EmployeeDto updateEmployee(Long id, EmployeeDto employeeDto){
        if(!employeeRepository.existsById(id)){
            return null;
        }

        Employee employee = employeeMapper.toEntity(employeeDto);
        employee.setId(id);
        employee.setName(employeeDto.getDtoName());
        employee.setAge(employeeDto.getAge());
        employee.setEmail(employeeDto.getEmail());
        employee.setPassword(employeeDto.getPassword());
        employee.setTeam(employeeDto.getTeam());
        employee.setTechnologies(employeeDto.getTechnologies());

        Employee updatedEmployee = employeeRepository.save(employee);
        return employeeMapper.toDto(updatedEmployee);
    }

    @Override
    public boolean deleteEmployee(Long id){
        if(!employeeRepository.existsById(id)){
            return false;
        }
        employeeRepository.deleteById(id);
        return true;
    }
}
