package com.example.SpringBootWebApplication.controllers;

import com.example.SpringBootWebApplication.dto.EmployeeDTO;
import com.example.SpringBootWebApplication.entities.EmployeeEntity;
import com.example.SpringBootWebApplication.repositories.EmployeeRepository;
import com.example.SpringBootWebApplication.services.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping(path="/employee")
public class EmployeeController {

    private final EmployeeRepository employeeRepository;

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeRepository employeeRepository, EmployeeService employeeService) {
        this.employeeRepository = employeeRepository;
        this.employeeService = employeeService;
    }


    @GetMapping(path="/{id}")
    public EmployeeDTO getEmployeeByIdByPathVariable(@PathVariable Long id){
       //return new EmployeeDTO(id,"Viraj","Viraj@gmail.com",33, LocalDate.of(2026,1,22),true);
        //return employeeRepository.findById(id).orElse(null);
        return employeeService.findById(id);
    }

    @GetMapping
    public EmployeeDTO getEmployeeByIdByRequestParam(@RequestParam Long id){
        return new EmployeeDTO(id,"Ruturaj","Ruturaj@gmail.com",28, LocalDate.of(2026,1,22),true);
    }

    @GetMapping(path="/getAllEmployees")
    public List<EmployeeEntity> getAllEmployee(@RequestParam(required=false) Integer age,
                                               @RequestParam(required=false) String name){
       // return new EmployeeDTO(199L,"Ruturaj","Ruturaj@gmail.com",28, LocalDate.of(2026,1,22),true);
        return employeeRepository.findAll();
    }

    @PostMapping
    public EmployeeEntity createEmployee(@RequestBody(required=false) EmployeeEntity employeeDTO){
        return employeeRepository.save(employeeDTO);
    }
}
