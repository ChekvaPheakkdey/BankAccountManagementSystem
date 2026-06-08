import java.util.ArrayList;
import java.util.List;

public class BankService {

   private final List<BankAccount> accounts = new ArrayList<>();

   public  BankAccount createSavingAccount(String accNo, String name , double initializeDeposit){
       SavingAccount acc = new SavingAccount(accNo,name,initializeDeposit);
       accounts.add(acc);
       return acc;

   }

   public BankAccount createCurrentAccount(String accNo, String name , double initializeDeposit){
       CurrentAccount currentAccount = new CurrentAccount(accNo,name,initializeDeposit);
       accounts.add(currentAccount);
       return  currentAccount;
   }

   // linear search
   public BankAccount findAccount(String accountNumber){
       for(BankAccount acc : accounts){
           if(acc.getAccountNumber().equals(accountNumber)){
               return  acc;
           }
       }
       return  null;
   }

   public boolean deposit(String accountNumber, double amount){
       BankAccount acc = findAccount(accountNumber);
       if(acc == null ||  amount <= 0){
           return false;
       }
       acc.deposit(amount);
       System.out.println("Deposit successful with $" + amount);
       return  true;
   }

   public boolean withdraw(String accountNumber, double amount){
       BankAccount acc = findAccount(accountNumber);

       if(acc == null || amount<= 0) return  false;
       double before = acc.getBalance();
       acc.withdraw(amount);

       boolean success = acc.getBalance() != before;
       return  success;
   }

   public Double getBalance(String accountNumber){
       BankAccount acc = findAccount(accountNumber);
       return (acc == null) ? null : acc.getBalance();

   }
}
