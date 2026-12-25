package com.data.jpa.service;


import com.data.jpa.model.Emp;
import com.data.jpa.repository.EmpRepository;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmpServiceTest {

    @Mock
    private EmpRepository repository;

    @InjectMocks
    private EmpService service;

    private Emp emp;

    @BeforeEach
    void setUp() {

        emp = new Emp(
                1L, "Ravi", "ravi@gmail.com",
                25, 50000
        );
    }

    @Test
    void testSaveEmployee() {

        when(repository.save(emp))
                .thenReturn(emp);

        Emp result = service.save(emp);

        assertNotNull(result);
        assertEquals("Ravi", result.getName());

        verify(repository, times(1)).save(emp);
    }

    @Test
    void testGetAllEmployees() {

        when(repository.findAll())
                .thenReturn(List.of(emp));

        List<Emp> result = service.getAll();

        assertEquals(1, result.size());

        verify(repository).findAll();
    }

    @Test
    void testGetEmployeeById() {

        when(repository.findById(1L))
                .thenReturn(Optional.of(emp));

        Emp result = service.getById(1L);

        assertEquals("Ravi", result.getName());
    }

    @Test
    void testEmployeeNotFound() {

        when(repository.findById(100L))
                .thenReturn(Optional.empty());

        assertThrows(ResponseStatusException.class,
                () -> service.getById(100L));
    }

    @Test
    void testInvalidSalary() {

        emp.setSalary(-5000);

        assertThrows(IllegalArgumentException.class,
                () -> service.save(emp));

        verify(repository, never()).save(any(Emp.class));
    }

    @Test
    void testDeleteEmployee() {

        when(repository.findById(1L))
                .thenReturn(Optional.of(emp));

        service.delete(1L);

        verify(repository, times(1)).delete(emp);
    }

    @Test
    void testDeleteNonExistingEmployee() {

        when(repository.findById(100L))
                .thenReturn(Optional.empty());

        assertThrows(ResponseStatusException.class,
                () -> service.delete(100L));

        verify(repository, never()).delete(any(Emp.class));
    }
}
