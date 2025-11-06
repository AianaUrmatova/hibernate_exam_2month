package backend.repository.impl;

import backend.confiq.HibernateConfig;
import backend.entities.Employee;
import backend.repository.EmployeeRepo;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import org.hibernate.HibernateException;

import java.util.List;

public class EmployeeRepoImpl implements EmployeeRepo {
    private final EntityManagerFactory entityManagerFactory = HibernateConfig.getEntityManagerFactory();

    @Override
    public List<Employee> getAllEmployeesSortedBySalary() {
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        try {
            return entityManager.createQuery(
                    "SELECT e FROM Employee e ORDER BY e.salary DESC",
                    Employee.class
            ).getResultList();
        } catch (HibernateException e) {
            System.out.println(e.getMessage());
            return List.of();
        } finally {
            entityManager.close();
        }
    }

    @Override
    public String save(Employee objectForSave) {
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        try {
            entityManager.getTransaction().begin();
            entityManager.persist(objectForSave);
            entityManager.getTransaction().commit();
            return "Employee successfully saved";
        } catch (HibernateException e) {
            if (entityManager.getTransaction().isActive()) {
                entityManager.getTransaction().rollback();
            }
            throw new HibernateException(e.getMessage());
        } finally {
            entityManager.close();
        }
    }

    @Override
    public Employee getById(Long id) {
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        try {
            return entityManager.find(Employee.class, id);
        } catch (HibernateException e) {
            System.out.println(e.getMessage());
            return new Employee();
        } finally {
            entityManager.close();
        }
    }

    @Override
    public List<Employee> getAll() {
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        try {
            return entityManager.createQuery("SELECT e FROM Employee e", Employee.class).getResultList();
        } catch (HibernateException e) {
            System.out.println(e.getMessage());
            return List.of();
        } finally {
            entityManager.close();
        }
    }

    @Override
    public String updateById(Long id, Employee objectForUpdate) {
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        try {
            entityManager.getTransaction().begin();
            Employee existingEmployee = entityManager.find(Employee.class, id);
            if (existingEmployee == null) {
                entityManager.getTransaction().rollback();
                return "Employee with id " + id + " not found";
            }
            if (objectForUpdate.getFirstName() != null) {
                existingEmployee.setFirstName(objectForUpdate.getFirstName());
            }
            if (objectForUpdate.getLastName() != null) {
                existingEmployee.setLastName(objectForUpdate.getLastName());
            }
            if (objectForUpdate.getAge() > 0) {
                existingEmployee.setAge(objectForUpdate.getAge());
            }
            if (objectForUpdate.getSalary() > 0) {
                existingEmployee.setSalary(objectForUpdate.getSalary());
            }
            if (objectForUpdate.getDepartment() != null) {
                existingEmployee.setDepartment(objectForUpdate.getDepartment());
            }
            entityManager.merge(existingEmployee);
            entityManager.getTransaction().commit();
            return "Employee successfully updated";
        } catch (HibernateException e) {
            if (entityManager.getTransaction().isActive()) {
                entityManager.getTransaction().rollback();
            }
            System.out.println(e.getMessage());
            return "Failed to update employee: " + e.getMessage();
        } finally {
            entityManager.close();
        }

    }

    @Override
    public String deleteById(Long id) {
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        try {
            entityManager.getTransaction().begin();
            Employee employeeToDelete = entityManager.find(Employee.class, id);
            if (employeeToDelete == null) {
                entityManager.getTransaction().rollback();
                return "Employee with id " + id + " not found";
            }
            entityManager.remove(employeeToDelete);
            entityManager.getTransaction().commit();
            return "Employee successfully deleted";
        } catch (HibernateException e) {
            if (entityManager.getTransaction().isActive()) {
                entityManager.getTransaction().rollback();
            }
            System.out.println(e.getMessage());
            return "Failed to delete employee: " + e.getMessage();
        } finally {
            entityManager.close();
        }
    }
}
