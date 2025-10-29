import java.io.Serializable;

public abstract class Employee implements Serializable {
    protected String id;
    protected String name;
    protected String designation;
    protected double basicSalary;
    
    public Employee(String id, String name, String designation, double basicSalary) {
        this.id = id;
        this.name = name;
        this.designation = designation;
        this.basicSalary = basicSalary;
    }
    
    public abstract double calculateGrossSalary();
    public abstract double calculateTax();
    public abstract double calculateNetSalary();
    
    public String getId() { return id; }
    public String getName() { return name; }
    public String getDesignation() { return designation; }
    public double getBasicSalary() { return basicSalary; }
    
    public void setName(String name) { this.name = name; }
    public void setDesignation(String designation) { this.designation = designation; }
    public void setBasicSalary(double basicSalary) { this.basicSalary = basicSalary; }
    
    @Override
    public String toString() {
        return String.format("ID: %s, Name: %s, Designation: %s, Basic Salary: ₹%.2f", 
                           id, name, designation, basicSalary);
    }
}