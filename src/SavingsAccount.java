public class SavingsAccount extends BankAccount
{
    //cont de economii,mosteneste BankAccount deci are deja owner,balance,deposit(),withdaw()
    //un cont de economii are bani,poti depune,poti retrage dar are in plus DOBANDA

    private double interestRate;

    public SavingsAccount(String owner,double balance,double interestRate) throws InvalidAmountException
    {
       super(owner,balance);

       if(interestRate<0)
       {
           throw new InvalidAmountException("Interest rate cannot be negative.");
       }

       this.interestRate=interestRate;
    }

    public void addInterest()  //adauga dobanda la bani
    {
        double interest=getBalance()*interestRate/100;

        try
        {
            deposit(interest);
        }
        catch(InvalidAmountException e)
        {
            System.out.println(e.getMessage());
        }
    }


    @Override
    public String toString() {
        return "SavingsAccount{" +
                "interestRate=" + interestRate +
                '}';
    }
}
