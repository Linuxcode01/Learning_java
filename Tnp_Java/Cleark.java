public class Cleark extends Employee {
    private double incentive;

    public Cleark(double salary, double incentive){
        super(salary);
        this.incentive = incentive;
    }

    public  double getSalary(){
        return super.getSalary() + incentive;
    }
}
