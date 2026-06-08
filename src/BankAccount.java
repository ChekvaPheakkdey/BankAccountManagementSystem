public  abstract class BankAccount {
    private String accountNumber;
    private double balance;
    private String accountHolderName;


    // method increase balance
    public void deposit(double amount){
        this.balance += amount;
        System.out.println("Deposit $" + amount);
    }

    public abstract void withdraw(double amount);

    // use getter and setters to access safely
    public String getAccountNumber(){
        return accountNumber;
    }
    public  void setAccountNumber(String accountNumber){
        this.accountNumber = accountNumber;
    }

    public double getBalance(){
        return balance;
    }

    public void setBalance(double balance){
        this.balance = balance;
    }

    public String getAccountHolderName(){
        return accountHolderName;
    }
    public void setAccountHolderName(String accountHolderName)
    {
        this.accountHolderName = accountHolderName;
    }



}
