public class Main {
    public static void main(String[] args)
    {
        try
        {
            //creare conturi
            BankAccount account1=new BankAccount("Andrei",1000);
            SavingsAccount account2=new SavingsAccount("Maria",2000,5);

            System.out.println(account1);
            System.out.println(account2);

            account1.deposit(500);
            account1.withdraw(300);

            account2.deposit(200);
            account2.withdraw(100);
            account2.addInterest();

            //test invalid: depunere negativa
           // account1.deposit(-50);   //sau account1.withdraw(50) si intra in blocul de catch 1

            account2.withdraw(5000);  //intra in blocul de catch 2

        }catch(InvalidAmountException e)
        {
            System.out.println("Invalid amount error:"+ e.getMessage());
        }catch(InsufficientFundsException e)
        {
            System.out.println("Insufficient funds error: "+ e.getMessage());
        }finally
        {
            System.out.println("Bank program ended.");
        }

    }
}