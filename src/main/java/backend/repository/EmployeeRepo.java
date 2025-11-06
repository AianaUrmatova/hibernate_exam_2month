package backend.repository;

import backend.entities.Employee;

import java.util.List;

public interface EmployeeRepo extends BaseCrud<Employee>{
    List<Employee> getAllEmployeesSortedBySalary();
}
