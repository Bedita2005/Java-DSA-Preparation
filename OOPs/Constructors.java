class Employee {
    int id;
    String name;

    Employee(int empId, String empName) {
        id = empId;
        name = empName;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
    }
}

public class Constructors {
    public static void main(String[] args) {
        Employee e1 = new Employee(101, "Rahul");
        Employee e2 = new Employee(102, "Priya");

        e1.display();
        e2.display();
    }
}
