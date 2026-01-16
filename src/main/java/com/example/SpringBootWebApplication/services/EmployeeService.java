package com.example.SpringBootWebApplication.services;

import com.example.SpringBootWebApplication.dto.EmployeeDTO;
import com.example.SpringBootWebApplication.entities.EmployeeEntity;
import com.example.SpringBootWebApplication.repositories.EmployeeRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeService {
    private final EmployeeRepository employeeRepository;

    private final ModelMapper modelMapper;

    public EmployeeService(EmployeeRepository employeeRepository, ModelMapper modelMapper) {
        this.employeeRepository = employeeRepository;
        this.modelMapper = modelMapper;
    }

    public EmployeeDTO findById(Long id) {
        EmployeeEntity employeeEntity=employeeRepository.findById(id).orElse(null);
        return modelMapper.map(employeeEntity,EmployeeDTO.class);
    }

    public EmployeeDTO save(EmployeeEntity employeeDTO) {
        EmployeeEntity employeeEntity=modelMapper.map(employeeDTO,EmployeeEntity.class);
        EmployeeEntity entity=employeeRepository.save(employeeEntity);
        return modelMapper.map(entity,EmployeeDTO.class);
    }

    public List<EmployeeDTO> findAll() {
        List<EmployeeEntity> listOfEmployeeEntities=employeeRepository.findAll();
        List<EmployeeDTO> employeeList= listOfEmployeeEntities.stream().map(employeeEntity->modelMapper.map(employeeEntity,EmployeeDTO.class)).collect(Collectors.toList());
        return employeeList;
    }
}
