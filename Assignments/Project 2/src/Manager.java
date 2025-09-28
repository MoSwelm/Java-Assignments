public class Manager extends Employee {
    double bonus;


    public Manager(){
        System.out.println("Manager Default Constructor");
    }

    public Manager(int id,String name,double baseSalary,double bonus) {
        super(id,name,baseSalary);
        this.bonus = bonus;
    }

    @Override
    public double calculateSalary() {
        return (this.baseSalary+this.bonus);
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Bonus is:: " + this.bonus);
    }
}
