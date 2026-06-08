public class CurrentAccount extends BankAccount{
    public CurrentAccount(String accNo, String name, double initializeDeposit) {
        setAccountNumber(accNo);
        setAccountHolderName(name);
        setBalance(initializeDeposit);
    }

    @Override
    public void withdraw(double amount) {
        if(getBalance() - amount >= -500 ){
            setBalance(getBalance() - amount );
            System.out.println("You withdrawal $" + amount);
        }else{
            System.out.println("Overdraft limit exceeded.");
        }
    }
}
