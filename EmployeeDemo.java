public class EmployeeDemo {
    public static void main(String[] args) {
        Employee e1 = new FullTimeEmployee("Madhava", 50000);
        Employee e2 = new PartTimeEmployee("Ravi", 5, 200);

        e1.display();
        e2.display();
    }
}