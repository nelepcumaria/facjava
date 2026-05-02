public class InvalidAmountException extends Exception  //inseamna ca ne facem propria exceptie
{
    //apare cand suma e gresita , de ex 0 sau negativa

    public InvalidAmountException(String message)
    {
        super(message); //trimitem mesajul catre cls Exception ca sa il putem afisa cu: e.getMessage()
    }


}
