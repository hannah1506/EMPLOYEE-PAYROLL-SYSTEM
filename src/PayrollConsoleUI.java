import java.util.*;

public class PayrollConsoleUI {
    private PayrollSystem payrollSystem;
    private Scanner scanner;
    
    public PayrollConsoleUI() {
        this.payrollSystem = new PayrollSystem();
        this.scanner = new Scanner(System.in);
    }
    
    public void start() {
        System.out.println("============================================");
        System.out.println("       EMPLOYEE PAYROLL SYSTEM");
        System.out.println("============================================");
        
        while (true) {
            System.out.println("\n=== MAIN MENU ===");
            System.out.println("1. Add New Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Find Employee by ID");
            System.out.println("4. Generate Individual Payslip");
            System.out.println("5. Generate All Payslips");
            System.out.println("6. Remove Employee");
            System.out.println("7. Exit");
            
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1:
                    addEmployee();
                    break;
                case 2:
                    viewAllEmployees();
                    break;
                case 3:
                    findEmployee();
                    break;
                case 4:
                    generatePayslip();
                    break;
                case 5:
                    payrollSystem.generateAllPayslips();
                    break;
                case 6:
                    removeEmployee();
                    break;
                case 7:
                    System.out.println("Thank you for using Employee Payroll System!");
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
    
    private void addEmployee() {
        System.out.println("\n--- ADD NEW EMPLOYEE ---");
        
        System.out.print("Enter Employee ID: ");
        String id = scanner.nextLine();
        
        System.out.print("Enter Employee Name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter Designation: ");
        String designation = scanner.nextLine();
        
        System.out.print("Enter Basic Salary: ₹");
        double basicSalary = scanner.nextDouble();
        scanner.nextLine();
        
        RegularEmployee newEmployee = new RegularEmployee(id, name, designation, basicSalary);
        payrollSystem.addEmployee(newEmployee);
        
        System.out.println(newEmployee.generatePayslip());
    }
    
    private void viewAllEmployees() {
        System.out.println("\n--- ALL EMPLOYEES ---");
        List<Employee> employees = payrollSystem.getAllEmployees();
        
        if (employees.isEmpty()) {
            System.out.println("No employees found in the system!");
            return;
        }
        
        System.out.printf("%-15s %-20s %-15s %-15s%n", 
                         "ID", "NAME", "DESIGNATION", "BASIC SALARY");
        System.out.println("-".repeat(70));
        
        for (Employee emp : employees) {
            System.out.printf("%-15s %-20s %-15s ₹%-14.2f%n", 
                            emp.getId(), emp.getName(), 
                            emp.getDesignation(), emp.getBasicSalary());
        }
        
        System.out.println("-".repeat(70));
        System.out.println("Total Employees: " + employees.size());
    }
    
    private void findEmployee() {
        System.out.println("\n--- FIND EMPLOYEE ---");
        System.out.print("Enter Employee ID to search: ");
        String id = scanner.nextLine();
        
        Employee emp = payrollSystem.findEmployeeById(id);
        if (emp != null) {
            System.out.println("Employee Found:");
            System.out.println(emp);
        } else {
            System.out.println("Employee with ID " + id + " not found!");
        }
    }
    
    private void generatePayslip() {
        System.out.println("\n--- GENERATE PAYSLIP ---");
        System.out.print("Enter Employee ID: ");
        String id = scanner.nextLine();
        
        Employee emp = payrollSystem.findEmployeeById(id);
        if (emp instanceof RegularEmployee) {
            System.out.println(((RegularEmployee) emp).generatePayslip());
        } else {
            System.out.println("Employee not found!");
        }
    }
    
    private void removeEmployee() {
        System.out.println("\n--- REMOVE EMPLOYEE ---");
        System.out.print("Enter Employee ID to remove: ");
        String id = scanner.nextLine();
        
        payrollSystem.removeEmployee(id);
    }
}