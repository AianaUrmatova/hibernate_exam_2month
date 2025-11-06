package backend.service.impl;

import backend.entities.Employee;
import backend.repository.EmployeeRepo;
import backend.repository.impl.EmployeeRepoImpl;
import backend.service.EmployeeServic;

import java.util.List;

public class EmployeeServiceImpl implements EmployeeServic {
    private final EmployeeRepo es = new EmployeeRepoImpl();
    @Override
    public List<Employee> getAllEmployeesSortedBySalary() {
        return es.getAllEmployeesSortedBySalary();
    }

    @Override
    public String save(Employee objectForSave) {
        return es.save(objectForSave);
    }

    @Override
    public Employee getById(Long id) {
        return es.getById(id);
    }

    @Override
    public List<Employee> getAll() {
        return es.getAll();
    }

    @Override
    public String updateById(Long id, Employee objectForUpdate) {
        return es.updateById(id, objectForUpdate);
    }

    @Override
    public String deleteById(Long id) {
        return es.deleteById(id);
    }
}
