package backend;

import backend.entities.Department;
import backend.entities.Employee;
import backend.service.DepartmentService;
import backend.service.EmployeeServic;
import backend.service.impl.DepartmentServiceImpl;
import backend.service.impl.EmployeeServiceImpl;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        DepartmentService departmentService = new DepartmentServiceImpl();
        EmployeeServic employeeService = new EmployeeServiceImpl();

        Department dept1 = new Department( "Information Technology", 50);
        Department dept2 = new Department("Human Resources", 20);
        Department dept3 = new Department( "Financial Management", 30);
        Department dept4 = new Department( "Enigma", 24);

        //todo Department
        departmentService.save(dept4);

        System.out.println(departmentService.getById(2L));

        System.out.println(departmentService.getAll());

        System.out.println(departmentService.updateById(2L, dept4));

        System.out.println(departmentService.deleteById(2L));

        System.out.println(departmentService.getDepartmentByMaxEmployees(50));

        //todo employee
        Employee employee = new Employee("Pepe", "Lolo", 22, 700);
        System.out.println(employeeService.save(employee));

        System.out.println(employeeService.getById(2L));

        System.out.println(employeeService.getAll());

        Employee employee1 = new Employee("Timur", "aa", 27, 1200);
        System.out.println(employeeService.updateById(2L, employee1));

        System.out.println(employeeService.deleteById(2L));

        System.out.println(employeeService.getAllEmployeesSortedBySalary());

    }
}
