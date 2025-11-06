package backend.entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

import static jakarta.persistence.CascadeType.PERSIST;
import static jdk.dynalink.StandardOperation.REMOVE;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Builder
@Entity
@Table(name = "departments")
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "department_seq")
    @SequenceGenerator(name = "department_gen", sequenceName = "department_seq", allocationSize = 1, initialValue = 1)
    Long id;
    String name;
    @Column(nullable = false)
    int maxEmployeeNumber;
    @OneToMany(cascade = {PERSIST}, mappedBy = "department")
    List<Employee> employees;

    public Department(String name, int maxEmployeeNumber) {
        this.name = name;
        this.maxEmployeeNumber = maxEmployeeNumber;
    }

    @Override
    public String toString() {
        return "Department{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", maxEmployeeNumber=" + maxEmployeeNumber +
                '}';
    }

}
