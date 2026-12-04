package com.bridgelabz.employeepayrollapp.repository;

import com.bridgelabz.employeepayrollapp.entity.Employee;
import org.junit.jupiter.api.Test;
import org.springframework.data.jpa.repository.JpaRepository;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import static org.junit.jupiter.api.Assertions.*;

/** Tests the repository interface declaration and entity typing.
 * Confirms Spring Data CRUD inheritance and employee ID mapping.
 */
class EmployeeRepositoryTest {
    // Verifies the repository is an interface.
    @Test void repositoryIsInterface() { assertTrue(EmployeeRepository.class.isInterface()); }
    // Verifies the repository extends Spring Data JPA.
    @Test void repositoryExtendsJpaRepository() { assertTrue(JpaRepository.class.isAssignableFrom(EmployeeRepository.class)); }
    // Verifies the repository declares Employee as its domain type.
    @Test void repositoryUsesEmployeeDomainType() { assertEquals(Employee.class, genericType(0)); }
    // Verifies the repository declares Integer as its identifier type.
    @Test void repositoryUsesIntegerIdType() { assertEquals(Integer.class, genericType(1)); }
    // Verifies the repository belongs to the repository package.
    @Test void repositoryUsesExpectedPackage() { assertEquals("com.bridgelabz.employeepayrollapp.repository", EmployeeRepository.class.getPackageName()); }
    // Verifies the repository adds no custom method declarations.
    @Test void repositoryDeclaresNoCustomMethods() { assertEquals(0, EmployeeRepository.class.getDeclaredMethods().length); }
    // Reads one generic argument from the declared JpaRepository interface.
    private Type genericType(int index) { Type parent = EmployeeRepository.class.getGenericInterfaces()[0]; return ((ParameterizedType) parent).getActualTypeArguments()[index]; }
}
