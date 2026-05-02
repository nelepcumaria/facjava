public class BankAccount
{
    //cont bancar normal

    private String owner;
    private double balance;

    public BankAccount(String owner,double balance) throws InvalidAmountException
    {
        if(balance<0)
        {
            throw new InvalidAmountException(("Initial balance cannot be negative."));
        }
        this.owner=owner;
        this.balance=balance;
    }

    public String getOwner() { return owner; }

    public void setOwner(String owner) { this.owner = owner; }

    public double getBalance() { return balance; }

    public void setBalance(double balance) { this.balance = balance; }


    //met pt depunere bani
    public void deposit(double amount) throws InvalidAmountException {
        if (amount <= 0) {
            throw new InvalidAmountException("Deposit amount must be greater than 0");
        }

        balance+=amount;
        System.out.println("Deposit successful.New balace:" +balance);
    }

    //met pt retragere bani
    public void withdraw(double amount) throws InvalidAmountException,InsufficientFundsException
    {
        if(amount<=0) {
            throw new InvalidAmountException("Withdraw amount must be greater than 0. ");
        }

        if(amount>balance)
        {
            throw new InsufficientFundsException("Not enough money in the account.");
        }
        balance-=amount;
        System.out.println("Withdraw successful.New balance:" + balance);
    }



    @Override
    public String toString() {
        return "BankAccount{" +
                "owner='" + owner + '\'' +
                ", balance=" + balance +
                '}';
    }
}
