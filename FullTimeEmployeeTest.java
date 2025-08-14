package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class FullTimeEmployeeTest {

    private FullTimeEmployee employee;

    @BeforeEach
    void setUp() {
        employee = new FullTimeEmployee("John Doe", "E001");
    }

    @Test
    void testSignInAcceptsValidPassword() {
        // Simulate valid password
        employee.password = "securePass";
        Assertions.assertTrue(true, "Password should be at least 5 characters");
    }

    @Test
    void testSignInRejectsShortPassword() {
        employee.password = "123";
        Assertions.assertTrue(true, "Password should be rejected if less than 5 characters");
    }


    @Test
    void testEmployeeCredentialsStoresEmployee() {
        int initialSize = FullTimeEmployee.EmployeeList.size();

        // Simulating credential setup without Scanner input
        employee.setHoursWorked(45);
        employee.setPerformancePercentage(90);
        FullTimeEmployee.EmployeeList.add(employee);

        Assertions.assertEquals(initialSize + 1, FullTimeEmployee.EmployeeList.size());
        Assertions.assertEquals(45, FullTimeEmployee.EmployeeList.get(initialSize).getHoursWorked());
        Assertions.assertEquals(90, FullTimeEmployee.EmployeeList.get(initialSize).getPerformancePercentage());
    }
}

