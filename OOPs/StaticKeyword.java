class Employee {
    int id;
    String name;
    static String company = "Google";

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    void display() {
        System.out.println(id + " " + name + " " + company);
    }
}

public class StaticKeyword {
    public static void main(String[] args) {
        Employee e1 = new Employee(101, "Rahul");
        Employee e2 = new Employee(102, "Priya");

        e1.display();
        e2.display();

        Employee.company = "Microsoft";

        e1.display();
        e2.display();
    }
}
