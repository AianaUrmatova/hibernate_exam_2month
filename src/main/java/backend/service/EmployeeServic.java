package backend.service;

import backend.entities.Employee;

import java.util.List;

public interface EmployeeServic extends BaseCrud<Employee>{
    List<Employee> getAllEmployeesSortedBySalary();
}
