import java.util.*;
import java.io.*;

public class PayrollSystem {
    private List<Employee> employees;
    private static final String DATA_FILE = "employees.dat";
    
    public PayrollSystem() {
        employees = new ArrayList<>();
        loadEmployees();
    }
    
    public void addEmployee(Employee employee) {
        if (findEmployeeById(employee.getId()) != null) {
            System.out.println("Error: Employee with ID " + employee.getId() + " already exists!");
            return;
        }
        employees.add(employee);
        saveEmployees();
        System.out.println("Employee added successfully!");
    }
    
    public Employee findEmployeeById(String id) {
        return employees.stream()
                       .filter(emp -> emp.getId().equalsIgnoreCase(id))
                       .findFirst()
                       .orElse(null);
    }
    
    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employees);
    }
    
    public boolean removeEmployee(String id) {
        boolean removed = employees.removeIf(emp -> emp.getId().equalsIgnoreCase(id));
        if (removed) {
            saveEmployees();
            System.out.println("Employee removed successfully!");
        } else {
            System.out.println("Employee with ID " + id + " not found!");
        }
        return removed;
    }
    
    public void generateAllPayslips() {
        if (employees.isEmpty()) {
            System.out.println("No employees found in the system!");
            return;
        }
        
        System.out.println("\n=== GENERATING ALL PAYSLIPS ===");
        for (Employee emp : employees) {
            if (emp instanceof RegularEmployee) {
                System.out.println(((RegularEmployee) emp).generatePayslip());
                System.out.println();
            }
        }
    }
    
    @SuppressWarnings("unchecked")
    private void loadEmployees() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(DATA_FILE))) {
            employees = (List<Employee>) ois.readObject();
            System.out.println("Employees data loaded successfully! (" + employees.size() + " employees)");
        } catch (FileNotFoundException e) {
            System.out.println("No existing data file found. Starting fresh.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading employees: " + e.getMessage());
        }
    }
    
    private void saveEmployees() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(employees);
        } catch (IOException e) {
            System.out.println("Error saving employees: " + e.getMessage());
        }
    }
}