public class Intern extends Employee{
    Intern(String name, int employeeID, double salary) {
        super(name, employeeID, salary);
    }

    void attendTraining() {
        System.out.println("Intern attending training.");
    }

    void submitReport() {
        System.out.println("Intern submitted a report.");
    }
}
