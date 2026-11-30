package Day8Task.Set2Java;

class Employee {
      private int emp_id;
        private String emp_name;
        private double salary;

        public Employee(int emp_id, String emp_name,double salary){
            this.emp_id = emp_id;
            this.emp_name = emp_name;
            this.salary = salary;
        }

    public int getEmp_id() {
        return emp_id;
    }

    public void setEmp_id(int emp_id) {
        this.emp_id = emp_id;
    }

    public String getEmp_name() {
        return emp_name;
    }

    public void setEmp_name(String emp_name) {
        this.emp_name = emp_name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public void displayDetails(){
        System.out.println("Employee ID :" + emp_id);
        System.out.println("Employee Name :" + emp_name);
        System.out.println("Employee Salary :" + salary);
    }
        

}

public class Main{
    public static void main(String[] args){
      Employee emp1 = new Employee(1,"Madhan",125000);

      emp1.displayDetails();

      
    }
}
