public class Developer extends Employee{
    Developer(String name, int employeeID, double salary) {
        super(name, employeeID, salary);
    }

    void writeCode() {
        System.out.println("Developer is writing code.");
    }

    void fixBug() {
        System.out.println("Developer fixed a bug.");
    }
}
