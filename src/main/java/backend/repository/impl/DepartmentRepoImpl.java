package backend.repository.impl;

import backend.confiq.HibernateConfig;
import backend.entities.Department;
import backend.repository.DepartmentRepo;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import org.hibernate.HibernateException;

import java.util.ArrayList;
import java.util.List;

public class DepartmentRepoImpl implements DepartmentRepo {
    private final EntityManagerFactory entityManagerFactory = HibernateConfig.getEntityManagerFactory();

    @Override
    public List<Department> getDepartmentByMaxEmployees(int count) {
        EntityManager entityManager = entityManagerFactory.createEntityManager();

        try {
            return entityManager.createQuery("select d from Department d where d.maxEmployeeNumber = :count ", Department.class)
                    .setParameter("count", count)
                    .getResultList();
        } catch (HibernateException e) {
            System.out.println(e.getMessage());
            return List.of();
        } finally {
            entityManager.close();
        }
    }

    @Override
    public String save(Department objectForSave) {
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        try {
            entityManager.getTransaction().begin();
            entityManager.persist(objectForSave);
            entityManager.getTransaction().commit();
            return "Department successfully saved";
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
    public Department getById(Long id) {
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        try {
            return entityManager.find(Department.class, id);
        } catch (HibernateException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public List<Department> getAll() {
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        List<Department> departments = new ArrayList<>();
        try {
            departments = entityManager.createQuery("select d from Department d", Department.class).getResultList();
            return departments;
        } catch (HibernateException e) {
            System.out.println(e.getMessage());
        }
        return List.of();
    }

    @Override
    public String updateById(Long id, Department objectForUpdate) {
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        try {
            entityManager.getTransaction().begin();
            Department existingDepartment = entityManager.find(Department.class, id);
            if (existingDepartment == null) {
                entityManager.getTransaction().rollback();
                return "Department with id " + id + " not found";
            }
            if (objectForUpdate.getName() != null) {
                existingDepartment.setName(objectForUpdate.getName());
            }
            existingDepartment.setMaxEmployeeNumber(objectForUpdate.getMaxEmployeeNumber());
            if (objectForUpdate.getEmployees() != null) {
                existingDepartment.setEmployees(objectForUpdate.getEmployees());
            }
            entityManager.merge(existingDepartment);
            entityManager.getTransaction().commit();
            return "Department successfully updated";
        } catch (HibernateException e) {
            if (entityManager.getTransaction().isActive()) {
                entityManager.getTransaction().rollback();
            }
            System.out.println(e.getMessage());
            return "Failed to update department: " + e.getMessage();
        } finally {
            entityManager.close();
        }

    }

    @Override
    public String deleteById(Long id) {
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        try {
            entityManager.getTransaction().begin();

            Department departmentToDelete = entityManager.find(Department.class, id);
            if (departmentToDelete == null) {
                entityManager.getTransaction().rollback();
                return "Department with id " + id + " not found";
            }

            entityManager.remove(departmentToDelete);
            entityManager.getTransaction().commit();
            return "Department successfully deleted";

        } catch (HibernateException e) {
            if (entityManager.getTransaction().isActive()) {
                entityManager.getTransaction().rollback();
            }
            System.out.println(e.getMessage());
            return "Failed to delete department: " + e.getMessage();
        } finally {
            entityManager.close();
        }

    }
}
