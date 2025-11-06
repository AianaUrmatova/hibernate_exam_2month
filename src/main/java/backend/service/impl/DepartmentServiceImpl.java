package backend.service.impl;

import backend.entities.Department;
import backend.repository.DepartmentRepo;
import backend.repository.impl.DepartmentRepoImpl;
import backend.service.DepartmentService;

import java.util.List;

public class DepartmentServiceImpl implements DepartmentService {
    private final DepartmentRepo departmentRepo = new DepartmentRepoImpl();

    @Override
    public List<Department> getDepartmentByMaxEmployees(int count) {
        return departmentRepo.getDepartmentByMaxEmployees(count);
    }

    @Override
    public String save(Department objectForSave) {
      return departmentRepo.save(objectForSave);
    }

    @Override
    public Department getById(Long id) {
        return departmentRepo.getById(id);
    }

    @Override
    public List<Department> getAll() {
        return departmentRepo.getAll();
    }

    @Override
    public String updateById(Long id, Department objectForUpdate) {
        return departmentRepo.updateById(id, objectForUpdate);
    }

    @Override
    public String deleteById(Long id) {
        return departmentRepo.deleteById(id);
    }
}
