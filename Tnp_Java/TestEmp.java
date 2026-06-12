public class TestEmp {
    public static void main(String[] args) {
       

        Manager m1 = new Manager(1500, 700);
        
        Cleark c1 = new Cleark(1300, 400);

        showSalary(m1);
        showSalary(c1);
      
    }

    public static void showSalary(Employee e){
        if(e instanceof Cleark){
            System.out.println("Cleark salary " + e.getSalary());
        }else{
            System.out.println("Manager salary "+ e.getSalary());
        }
    }


    // public static void getSalary(Manager m){
    //     System.out.println("manager salary : " + m.getSalary());
    // }

    // public static void getSalary(Cleark c){
    //     System.out.println("Cleark slary : " + c.getSalary());
    // }
    
}
