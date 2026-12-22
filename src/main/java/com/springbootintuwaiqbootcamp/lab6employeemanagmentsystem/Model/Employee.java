package com.springbootintuwaiqbootcamp.lab6employeemanagmentsystem.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class Employee {
    @NotEmpty(message = "The id cannot be null")
    @Size(min = 3, message = "The length id must be larger than 2 characters")
    private String ID;
    @NotEmpty(message = "The name cannot be empty")
    @Size(min = 5, message = "The name length must be more than 4 characters")
    @Pattern(regexp = "^[A-Za-z]+(?: [A-Za-z]+)*$", message = "The name must contain only letters and single spaces between words")
    private String name;
    @Email
    private String email;
    @Pattern(regexp = "^05\\d+$", message = "The phone number must start with 05 and contain digits only")
    @Size(min = 10, max = 10, message = "Must consist of exactly 10 digits")
    private String phoneNumber;
    @NotNull(message = "cannot be null")
    @Positive(message = "The age must be a natural number")
    @Min(value = 26, message = "The age must be more than 25")
    private int age;
    @NotEmpty(message = "The position cannot be null")
    @Pattern(regexp = "supervisor|coordinator", message = "The position must be supervisor / coordinator")
    private String position;
    @NotNull(message = "The onLeave cannot be null")
    @AssertFalse(message = "The on leave must be false in initialize time")
    private boolean onLeave;
    @NotNull(message = "The date cannot be empty")
    @PastOrPresent(message = "The date should be in the present or past only")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate hireDate;
    @NotNull(message = "The annual leave cannot be null")
    @Positive(message = "The annual leave must be a positive number")
    private int annualLeave;





}
