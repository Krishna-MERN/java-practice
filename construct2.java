class Employee {

    private String name;
    private int id;
    private double salary;

    // No-argument constructor
    Employee() {
        this("Unknown", 0, 0.0);
    }

    // Parameterized constructor
    Employee(String name, int id, double salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }

    // Copy constructor
    Employee(Employee other) {
        this(other.name, other.id, other.salary);
    }

    void display() {
        System.out.println("Name   : " + name);
        System.out.println("ID     : " + id);
        System.out.println("Salary : " + salary);
    }
}

public class construct2 {
    public static void main(String[] args) {

        Employee e1 = new Employee();
        Employee e2 = new Employee("Hardik", 101, 50000);
        Employee e3 = new Employee(e2);

        e1.display();
        System.out.println();

        e2.display();
        System.out.println();

        e3.display();
    }
}