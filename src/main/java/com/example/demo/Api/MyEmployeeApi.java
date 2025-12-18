package com.example.demo.Api;

import com.example.demo.Models.Employee;
import com.example.demo.Service.EmployeeService;
import com.example.demo.Service.MyEmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class MyEmployeeApi {
    public final MyEmployeeService myEmployeeService;

    @PostMapping("/registr")
    public void registr(@RequestBody Employee employee){myEmployeeService.registr(employee);}

    @GetMapping("/items")
    @PreAuthorize("hasAuthority('ROLE_USER')")
    public ResponseEntity<?> getAll(){return ResponseEntity.ok("You are authorized!");}
}
