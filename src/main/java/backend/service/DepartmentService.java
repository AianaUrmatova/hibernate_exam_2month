package backend.service;

import backend.entities.Department;

import java.util.List;

public interface DepartmentService extends BaseCrud<Department>{
    List<Department> getDepartmentByMaxEmployees(int count);
}
