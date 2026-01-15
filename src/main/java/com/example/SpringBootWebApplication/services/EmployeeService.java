package com.example.SpringBootWebApplication.services;

import com.example.SpringBootWebApplication.dto.EmployeeDTO;
import com.example.SpringBootWebApplication.entities.EmployeeEntity;
import com.example.SpringBootWebApplication.repositories.EmployeeRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public EmployeeDTO findById(Long id) {
        EmployeeEntity employeeEntity=employeeRepository.findById(id).orElse(null);
        ModelMapper modelMapper=new ModelMapper();
        //modelMapper.map(employeeEntity,EmployeeDTO.class);
        return modelMapper.map(employeeEntity,EmployeeDTO.class);
    }
}
