public class SalesPerson extends Employee {

    double commission;

    public SalesPerson() {
        System.out.println("SalesPerson constructor");
    }

    public SalesPerson(int id,String name,double baseSalary, double commission) {
        super(id,name,baseSalary);
        this.commission=commission;

    }
    @Override
    public double calculateSalary() {
        return (this.baseSalary+this.commission);
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Commission is:: " + this.commission);
    }

}
