public class EmployeeApp {
    public static void main(String[] args) {

        Employee emp1 = new Employee(101, "Rajitha", 50000);
        Employee emp2 = new Employee(102, "Kiran", 60000);

        emp1.displayDetails();
        emp2.displayDetails();

        System.out.println("Total Salary = " + (emp1.getSalary() + emp2.getSalary()));
    }
}
