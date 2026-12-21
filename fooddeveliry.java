/**
 * Don't change the class name or method name.
 * Write only the logic inside the class and methods.
 * No need to write the main method, as your code will be tested internally.
 */
class Employee {

    /**
     * Create variables named employeeId,
     * name, role, and grossSalary.
     */
    public String employeeId; 
     public String name;
     public String role;
     public double grossSalary;

    public Employee(String employeeId, String name, String role, double grossSalary) {
        // Write your code here
        this.employeeId= employeeId; this.name= name; this.role= role; this.grossSalary= grossSalary;
    }

    public void printSalarySlip() {
        // Write your code here
        System.out.println("Employee ID: "+employeeId);
         System.out.println("Name: "+name);
          System.out.println("Role: "+role);
           System.out.println("Salary Breakdown:");
            System.out.printf("Gross Salary: %.2f%n",grossSalary);
            
    }
}

class PayrollSalaryProcessor extends Employee {

    public PayrollSalaryProcessor(String employeeId, String name, String role, double grossSalary) {
        // Write your code here
        super(employeeId,name,role,grossSalary);
    }

    @Override
    public void printSalarySlip() {
        // Write your code here
        super.printSalarySlip();
        double tax=0;
      
        if(role.equals("Software Engineer")){
            tax=grossSalary*10/100;
            System.out.printf("Tax (10%%): %.2f%n",tax);
        }else if(role.equals("Manager")){
            tax=grossSalary*20/100;
            System.out.printf("Tax (20%%): %.2f%n",tax);
        }else if(role.equals("Intern")){
            tax=0;
            System.out.printf("Tax (0%%): %.2f%n",tax);
        }
        double netSalary=grossSalary-tax;
        System.out.printf("Net Salary: %.2f%n",netSalary);
    }
}
