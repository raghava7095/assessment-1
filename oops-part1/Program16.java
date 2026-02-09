// 16. Create a subclass called FactoryEmployee, for all factory employees we need to store bus_no, emp_boards.Create a super class related to this subclass.
class Employee{
    int emp_id;
    String emp_name;
    double salary;
    Employee(int emp_id,String emp_name,double salary){
        this.emp_id = emp_id;
        this.emp_name = emp_name;
        this.salary = salary;
    }
}
class FactoryEmployee extends Employee{
    int bus_no;
    boolean emp_boards;
    FactoryEmployee(int emp_id,String emp_name,double salary,int bus_no,boolean emp_boards) {
        super(emp_id, emp_name, salary);
        this.bus_no = bus_no;
        this.emp_boards = emp_boards;
    }
}
public class Program16{
    public static void main(String[] args){
        FactoryEmployee fe = new FactoryEmployee(101, "Raghava", 30000, 12, true);
        System.out.println("Employee Name: " + fe.emp_name);
        System.out.println("Bus No: " + fe.bus_no);
    }
}