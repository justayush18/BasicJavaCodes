class Employee {
    int salary;
    String name;

    public int getSalary(){
        return salary;
    }

    public String getName(){
        return name;
    }
}

public class OopsPractice1 {
    public static void main(String[] args) {
        Employee emp = new Employee();
        emp.name = "Ayush";
        emp.salary = 12000;
        System.out.print("Employee name is " + emp.getName());
        System.out.println(" and his salary is $" + emp.getSalary());
    }
}
