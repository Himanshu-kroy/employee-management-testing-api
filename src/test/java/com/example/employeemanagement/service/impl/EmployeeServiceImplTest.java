package com.example.employeemanagement.service.impl;

import com.example.employeemanagement.dto.EmployeeDto;
import com.example.employeemanagement.entity.Employee;
import com.example.employeemanagement.exception.ResourceNotFoundException;
import com.example.employeemanagement.repository.EmployeeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceImplTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeServiceImpl employeeService;

    private EmployeeDto employeeDto;
    private Employee employee;

    @BeforeEach
    void setUp() {
        employeeDto = EmployeeDto.builder()
                .firstName("Jane")
                .lastName("Doe")
                .email("jane.doe@example.com")
                .department("Engineering")
                .salary(120000.0)
                .build();

        employee = Employee.builder()
                .id(1L)
                .firstName("Jane")
                .lastName("Doe")
                .email("jane.doe@example.com")
                .department("Engineering")
                .salary(120000.0)
                .build();
    }

    @Test
    void createEmployee_shouldSaveAndReturnEmployee() {
        when(employeeRepository.save(org.mockito.ArgumentMatchers.any(Employee.class))).thenReturn(employee);

        EmployeeDto created = employeeService.createEmployee(employeeDto);

        assertEquals("Jane", created.getFirstName());
        assertEquals("jane.doe@example.com", created.getEmail());
        verify(employeeRepository).save(org.mockito.ArgumentMatchers.any(Employee.class));
    }

    @Test
    void getEmployeeById_shouldReturnEmployeeWhenFound() {
        when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));

        EmployeeDto found = employeeService.getEmployeeById(1L);

        assertEquals(1L, found.getId());
        assertEquals("Jane", found.getFirstName());
        verify(employeeRepository).findById(1L);
    }

    @Test
    void getAllEmployees_shouldReturnAllEmployees() {
        when(employeeRepository.findAll()).thenReturn(List.of(employee));

        List<EmployeeDto> employees = employeeService.getAllEmployees();

        assertEquals(1, employees.size());
        assertEquals("Jane", employees.get(0).getFirstName());
        verify(employeeRepository).findAll();
    }

    @Test
    void updateEmployee_shouldUpdateAndReturnEmployee() {
        when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));
        when(employeeRepository.save(org.mockito.ArgumentMatchers.any(Employee.class))).thenReturn(employee);

        EmployeeDto updated = employeeService.updateEmployee(1L, employeeDto);

        assertEquals("Jane", updated.getFirstName());
        assertEquals("Engineering", updated.getDepartment());
        verify(employeeRepository).findById(1L);
        verify(employeeRepository).save(org.mockito.ArgumentMatchers.any(Employee.class));
    }

    @Test
    void deleteEmployee_shouldDeleteEmployee() {
        when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));

        employeeService.deleteEmployee(1L);

        verify(employeeRepository).findById(1L);
        verify(employeeRepository).delete(employee);
    }

    @Test
    void employeeNotFound_shouldThrowResourceNotFoundException() {
        when(employeeRepository.findById(99L)).thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class,
                () -> employeeService.getEmployeeById(99L));

        assertEquals("Employee not found with id: 99", exception.getMessage());
        verify(employeeRepository).findById(99L);
    }
}
