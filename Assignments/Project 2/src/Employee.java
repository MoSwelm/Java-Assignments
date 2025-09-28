public abstract class Employee {

    public Employee() {}

    private static int employeeCount = 0;

    private int id;
    private String name;
    double baseSalary;

    public Employee(int id, String name, double baseSalary) {
        this.id = id;
        this.name = name;
        this.baseSalary = baseSalary;
        employeeCount++;
    }

    public static int getEmployeeCount() {
        return employeeCount;
    }

    public abstract double calculateSalary();

    public void displayInfo() {
        System.out.println("ID: " + this.id);
        System.out.println("Name: " + this.name);
        System.out.println("Base Salary: " + this.baseSalary);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

}
