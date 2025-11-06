package backend.repository;

import backend.entities.Department;

import java.util.List;

public interface DepartmentRepo extends BaseCrud<Department> {
    List<Department> getDepartmentByMaxEmployees(int count);
}
