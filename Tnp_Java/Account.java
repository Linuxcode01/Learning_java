public class Account {
    private double balance;

    public Account(double balance){
        this.balance = balance;
    }
    
    public double withdraw(double amount) throws BalanceException{
        if(amount <= balance){
            balance -= amount;
        }else{
           throw new BalanceException("Insufficient Funds");
            
        }
        return balance ;
    }

    public static void main(String[] args) {
        Account a1 = new Account(202);
        try {
            a1.withdraw(200);
        } catch (BalanceException e) {
           
            e.printStackTrace();
            System.out.println(e.toString());
            System.out.println(e.getMessage());
        }
    }
}
