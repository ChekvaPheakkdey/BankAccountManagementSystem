
public class BankAccountManagement {
    public static void main(String[] args) {

        BankService service = new BankService();

        outerLoop:
        while (true){
            int choice = InputUtils.getInt("Enter your choice\n" +
                    " 1.saving account\n 2.current account\n 3.withdraw\n 4.deposit\n 5.check balance\n 6.exit\n");


                switch (choice){
                    case 1:
                        String accNo = InputUtils.getString("Enter account number: ");
                        String accountSavingName = InputUtils.getString("Enter your saving account name : ");
                        double savingDeposit = InputUtils.getInt("Enter your saving deposit:");
                        service.createSavingAccount(accNo,accountSavingName,savingDeposit);
                    break;
                    case 2:
                        String accNumber = InputUtils.getString("Enter account number: ");
                        String currentname = InputUtils.getString("Enter your cuurent name: ");
                        double currentDeposit = InputUtils.getDouble("Enter current deposit: ");
                        service.createCurrentAccount(accNumber,currentname,currentDeposit);
                    break;
                    case 3:
                        String accno = InputUtils.getString("Enter account number: ");
                        double withdrawAmount = InputUtils.getDouble("Enter withdraw amount: ");
                        service.withdraw(accno,withdrawAmount);
                    break;
                    case 4:
                        String accno1 = InputUtils.getString("Enter account number: ");
                        double depositAmount = InputUtils.getDouble("Enter your deposit amount:");
                        service.deposit(accno1,depositAmount);

                    break;
                    case  5:
                        String acNum = InputUtils.getString("Enter account number: ");
                        Double balance = service.getBalance(acNum);
                        System.out.println("Balance: " + balance);
                        break;

                    case 6:
                        System.out.println("Good bye!");
                        break outerLoop;
                }

        }
    }
}