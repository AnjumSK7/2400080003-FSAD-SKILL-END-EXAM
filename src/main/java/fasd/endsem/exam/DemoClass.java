package fasd.endsem.exam;

import javax.persistence.*;

@Entity
@Table(name = "employee")
public class DemoClass {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int empId;

    private String empName;
    private String role;
    private double salary;
    private String department;
    private boolean active;

    public DemoClass() {}

    public DemoClass(String empName, String role, double salary, String department, boolean active) {
        this.empName = empName;
        this.role = role;
        this.salary = salary;
        this.department = department;
        this.active = active;
    }

    public int getEmpId() { return empId; }
    public void setEmpId(int empId) { this.empId = empId; }

    public String getEmpName() { return empName; }
    public void setEmpName(String empName) { this.empName = empName; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
