package com.example.demo.Dto;


import com.example.demo.Models.Team;
import com.example.demo.Models.Technology;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDto {
    private Long id;
    private String dtoName;
    private int age;
    private String email;
    private String password;
    private Team team;
    private Set<Technology> technologies;
}
