public class RegularEmployee extends Employee {
    private double hra;
    private double da;
    private double medicalAllowance;
    
    public RegularEmployee(String id, String name, String designation, double basicSalary) {
        super(id, name, designation, basicSalary);
        calculateAllowances();
    }
    
    private void calculateAllowances() {
        this.hra = basicSalary * 0.25;
        this.da = basicSalary * 0.15;
        this.medicalAllowance = basicSalary * 0.10;
    }
    
    @Override
    public double calculateGrossSalary() {
        return basicSalary + hra + da + medicalAllowance;
    }
    
    @Override
    public double calculateTax() {
        double grossSalary = calculateGrossSalary();
        if (grossSalary <= 25000) return 0;
        else if (grossSalary <= 50000) return grossSalary * 0.05;
        else if (grossSalary <= 100000) return grossSalary * 0.10;
        else return grossSalary * 0.15;
    }
    
    @Override
    public double calculateNetSalary() {
        return calculateGrossSalary() - calculateTax();
    }
    
    public String generatePayslip() {
        return String.format(
            "\n=== PAYSLIP ===\n" +
            "Employee ID: %s\n" +
            "Name: %s\n" +
            "Designation: %s\n" +
            "Basic Salary: ₹%.2f\n" +
            "HRA: ₹%.2f\n" +
            "DA: ₹%.2f\n" +
            "Medical Allowance: ₹%.2f\n" +
            "Gross Salary: ₹%.2f\n" +
            "Tax Deduction: ₹%.2f\n" +
            "Net Salary: ₹%.2f\n" +
            "=================",
            id, name, designation, basicSalary, hra, da, medicalAllowance,
            calculateGrossSalary(), calculateTax(), calculateNetSalary()
        );
    }
}