package org.example;

public class Employees {
    private int id;
    private String name;
    private Integer managerId;
    private int salary;
    public Employees(int id, String name, Integer managerId, int salary) {
        this.id = id;
        this.name = name;
        this.managerId = managerId;
        this.salary = salary;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public Integer getManagerId() {
        return managerId;
    }
    public void setManagerId(Integer managerId) {
        this.managerId = managerId;
    }
    public int getSalary() {
        return salary;
    }
    public void setSalary(int salary) {
        this.salary = salary;
    }
    @Override
    public String toString() {
        return "Employees [id=" + id + ", name=" + name + ", managerId=" + managerId + ", salary=" + salary + "]";
    }

    
}
