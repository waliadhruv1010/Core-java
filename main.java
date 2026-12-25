class BankAccount{
    private int accountNumber;
    private double accountBalance;
    static int totalAccounts =0;

    BankAccount(int accountNumber,int accountBalance) {
        this.accountNumber = accountNumber;
        this.accountBalance = accountBalance;
        totalAccounts++;
    }

    public void deposit(double amount){
        if(amount>0){
            accountBalance +=amount;
        }
    }
    public void withdrawl(double  amount){
        if(amount > 0 && amount<accountBalance ){
            accountBalance -= amount;
        }
    }
    public double getaccountBalance(){
        return accountBalance;
    }
    public void display(){
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Account Balance : " + accountBalance);
    }    
}

public class main{
    public static void main(String[] args) {
        BankAccount account = new BankAccount(10000012,50000);
        account.deposit(20001);
        account.withdrawl(1);
        account.display();

        System.out.println("Total account : " + BankAccount.totalAccounts);
    }
}