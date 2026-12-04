package com.bridgelabz.employeepayrollapp.service;

import org.junit.jupiter.api.Test;
import org.springframework.stereotype.Service;
import java.lang.reflect.Modifier;
import static org.junit.jupiter.api.Assertions.*;

/** Tests the service layer component declaration.
 * Covers the current service shell before business operations are added.
 */
class EmployeeServiceTest {
    // Verifies EmployeeService can be instantiated.
    @Test void serviceCanBeInstantiated() { assertNotNull(new EmployeeService()); }
    // Verifies EmployeeService is a public class.
    @Test void serviceClassIsPublic() { assertTrue(Modifier.isPublic(EmployeeService.class.getModifiers())); }
    // Verifies EmployeeService belongs to the service package.
    @Test void serviceUsesServicePackage() { assertEquals("com.bridgelabz.employeepayrollapp.service", EmployeeService.class.getPackageName()); }
    // Verifies Spring recognizes EmployeeService as a service component.
    @Test void serviceHasServiceAnnotation() { assertNotNull(EmployeeService.class.getAnnotation(Service.class)); }
    // Verifies EmployeeService is a concrete class.
    @Test void serviceIsConcrete() { assertFalse(Modifier.isAbstract(EmployeeService.class.getModifiers())); }
    // Verifies the service does not declare a superclass other than Object.
    @Test void serviceUsesObjectAsBaseClass() { assertEquals(Object.class, EmployeeService.class.getSuperclass()); }
}
