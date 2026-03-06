public class Manager extends Employee{
    Manager(String name, int employeeID, double salary) {
        super(name, employeeID, salary);
    }

    void assignTask() {
        System.out.println("Manager assigned a task.");
    }

    void approveLeave() {
        System.out.println("Manager approved leave.");
    }
}
