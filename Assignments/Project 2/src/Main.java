
public class Main {
    public static void main(String[] args) {

        Employee[] employees = new Employee[4];
        employees[0] = new Manager(1,"mohamed",20000,1000);
        employees[1] = new SalesPerson(2,"ahmed",10000,20000);
        employees[2] = new Manager(3,"abdalrahman",50000,2000);
        employees[3] = new Intern(4,"swelm",3000);


        for (Employee emp : employees) {
            emp.displayInfo();
            System.out.println("Gross Salary:: " + emp.calculateSalary());

            if (emp instanceof Manager) {
                System.out.println("Role: Manager");
            } else if (emp instanceof SalesPerson) {
                System.out.println("Role: SalesPerson");
            } else if (emp instanceof Intern) {
                System.out.println("Role: Intern");
            }

            System.out.println("-------------------");
        }

        System.out.println("Total number of employees:: " + Employee.getEmployeeCount());

    }
}