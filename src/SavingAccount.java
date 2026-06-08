public class SavingAccount extends BankAccount{

    public SavingAccount(String accNo, String name, double initializeDeposit) {
        setAccountNumber(accNo);
        setAccountHolderName(name);
        setBalance(initializeDeposit);
    }

    @Override
    public void withdraw(double amount) {

        if(getBalance() - amount >= 100 ){
          setBalance(getBalance() - amount );
            System.out.println("You withdrawal $" + amount);
        }else{
            System.out.println("Minimum balance of $100 required. ");
        }

    }
}
