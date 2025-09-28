public class Intern extends Employee {


    public Intern(){
        System.out.println("Intern constructor");
    }

    public Intern(int id,String name,double baseSalary){
        super(id,name,3000);
    }

    @Override
    public double calculateSalary() {
        return 3000;
    }
}
