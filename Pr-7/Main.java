// 7.
// Create a class Employee and override getSalary() in Manager.
class Employee {
    double getSalary() {
        return 30000;  
    }
}

class Manager extends Employee {
    @Override
    double getSalary() {
        return 60000;  
    }
}

public class Main {
    public static void main(String[] args) { 
        Employee emp = new Manager();
        System.out.println("Manager Salary: " + emp.getSalary());
    }
}