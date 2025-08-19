package streamAPI;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class Employee {
    private int id;
    private String name;
    private String department;
    private double salary;
    List<String> skills;
    LocalDate hireDate;
    private Optional<Integer> managerId;

    public Employee( int id,String name, String department, double salary, List<String> skills, LocalDate hireDate, Optional<Integer> managerId) {
        this.name = name;
        this.id = id;
        this.department = department;
        this.salary = salary;
        this.skills = skills;
        this.hireDate = hireDate;
        this.managerId = managerId;
    }

    public Employee(int id, String name, String department, double salary, List<String> skills, LocalDate hireDate) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.skills = skills;
        this.hireDate = hireDate;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", department='" + department + '\'' +
                ", salary=" + salary +
                ", skills=" + skills +
                ", hireDate=" + hireDate +
                ", managerId=" + managerId +
                '}';
    }

    public Optional<Integer> getManagerId() {
        return managerId;
    }

    public void setManagerId(Optional<Integer> managerId) {
        this.managerId = managerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public List<String> getSkills() {
        return skills;
    }

    public void setSkills(List<String> skills) {
        this.skills = skills;
    }

    public LocalDate getHireDate() {
        return hireDate;
    }

    public void setHireDate(LocalDate hireDate) {
        this.hireDate = hireDate;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return id == employee.id && Double.compare(salary, employee.salary) == 0 && Objects.equals(name, employee.name) && Objects.equals(department, employee.department) && Objects.equals(skills, employee.skills) && Objects.equals(hireDate, employee.hireDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, department, salary, skills, hireDate);
    }


}
