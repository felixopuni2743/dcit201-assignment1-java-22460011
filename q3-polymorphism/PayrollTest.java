// Name: FELIX OPUNI BOADU
// Student ID: 22460011
// Question 3: Polymorphism

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama", "E001", 3000),
            new HourlyEmployee("Kojo", "E002", 20, 170),
            new CommissionEmployee("Esi", "E003", 2000, 10000, 0.05),
            new Intern("Yaw", "E004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.println("Total payroll: GHS " + String.format("%.2f", Payroll.totalPayroll(staff)));
        System.out.println("Kojo's bonus: GHS " + String.format("%.2f", Payroll.calculateBonus(staff[1])));
        System.out.println("Kojo's 15% bonus: GHS " + String.format("%.2f", Payroll.calculateBonus(staff[1], 15)));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}