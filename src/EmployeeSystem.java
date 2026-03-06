public class EmployeeSystem {
    public static void main(String[] args) {
    Manager manager = new Manager("John", 101, 5000);
        manager.displayInfo();
        manager.assignTask();
        manager.approveLeave();

        System.out.println();

    Developer developer = new Developer("Alice", 102, 4000);
        developer.displayInfo();
        developer.writeCode();
        developer.fixBug();

        System.out.println();

    Intern intern = new Intern("Bob", 103, 1500);
        intern.displayInfo();
        intern.attendTraining();
        intern.submitReport();
}
}
