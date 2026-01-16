package com.example.SpringBootWebApplication.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDTO {

    Long id;

    String name;

    String email;

    Integer age;

    LocalDate dateOfJoining;

    Boolean isActive;

}
