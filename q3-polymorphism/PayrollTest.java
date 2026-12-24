// Name: David Doe | Student ID: 22492645 | Question 3
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama Mensah", "S001", 4000),
            new HourlyEmployee("Kofi Boateng", "H002", 20, 170),
            new CommissionEmployee("Esi Owusu", "C003", 2000, 30000, 0.05),
            new Intern("Yaw Asante", "I004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("Bonus at 10%%: GHS %.2f%n", Payroll.calculateBonus(staff[0]));
        System.out.printf("Bonus at 15%%: GHS %.2f%n", Payroll.calculateBonus(staff[0], 15));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}