package Day8Task.Set2Java;


class Employee {
    int emp_id;
    String emp_name;
    double BasicSalary;

    public Employee(int emp_id, String emp_name,double BasiSalary) {
        this.emp_id = emp_id;
        this.emp_name = emp_name;
        this.BasicSalary = BasiSalary;
    }


    double calculateSalary(){
        return BasicSalary;
    }

}
class Emp extends Employee{

    Emp(int emp_id, String emp_name, double BasicSalary){
        super(emp_id,emp_name,BasicSalary);
    }

    @Override 
    double calculateSalary(){
        return BasicSalary + (BasicSalary * 10/100);
    }
}
public class Developer {
    public static void main(String[] args) {
        Emp e1 = new Emp(1 , "Madhan", 125000);

        System.out.println("Employee ID:" +  e1.emp_id);
        System.out.println("Employee Name:" + e1.emp_name);
        System.out.println("Employee salary:" + e1.BasicSalary);

        System.out.println("Final Salary:" + e1.calculateSalary());

    }
    
}
