package exceptions;

//clasa principala in care testam o exceptie custom: arata o exceptie creata de mine,adica InvalidAgeException
public class InClass {


    public static void main(String[] args)
    {
      //in mom in care o exceptie este aruncata in interiorul blocului try,executia:
      //  1.se opreste imediat in acel punct
      //  2.restul liniilor din try NU se mai executa
      //  3.programul sare direct in primul catch compatibil

        //try: zona unde punem cod care poate genera o problema

        try{  //met e declarata static,deci se apeleaza cu 'NumeClasa.metoda()' si nu trb creat obiectul
            InClass.validateAge(5);   //aici se apeleaza met validateAge(5);met poate arunca InvalidAgeException;  cum 5<18 se arunca exceptia,asta inseamna:
            System.out.println("test");  //ca linia asta NU se mai executa pt ca validateAge arunca exceptie; programul sare direct in blocul catch,apoi intra in finally
        }catch(InvalidAgeException e) {
            System.out.println("avem o exceptie"); //aici ajunge progrmaul daca apare InvalidAgeException
            System.out.println(e.getMessage());//dupa afiseaza mesajul transmis in exceptie: "Age must..."

        }finally{ //finally se executa mereu: si daca apare exceptie si daca nu apare
            System.out.println("se executa intotdeauna");
        }
        //programul continua dupa try-catch-finally
        System.out.println("dupa zona problematica"); //apoi cotinua dupa tot blocul:
        //deci outupul o sa fie: avem o exceptie,Age must be 18 or above,se executa intotdeauna,dupa zona probelmatica
    }

    //met verifica varsta
    //"throws InvalidException" spune ca met POATE arunca aceasta exceptie
    public static void validateAge(int age) throws InvalidAgeException {
        if (age<18){ //daca varsta e < decat 18,aruncam o exceptie
            throw new InvalidAgeException("Age must be 18 or above");//arunca exceptia definita mai jos de mine
        }
        //daca age>=18,met se termina normal
    }
}

//exceptie custom=exceptie creata de noi
//cand definesc eu o exceptie,trb sa ii fac o clasa,pt ca exceptiile sunt obiecte,iar obiectele provin din clase
class InvalidAgeException extends Exception{ //InvalidAgeException este o excepție nouă bazată pe Exception (clasa exceptiilor)

    //constructorul primeste un mesaj
    public InvalidAgeException(String m)
    {
        super(m); //super(m) trimite mesajul catre clasa parinte Exception
    }
}

//throw vs throws:
//throw se foloseste cand chiar arunci exceptia adica "opresc executia aici si trimit mesajul mai departe"
//throws se scrie in antetul metodei: "metoda asta poate produce aceasta execeptie,deci cine o apeleaza trb sa o trateze"

//Exception (clasa părinte) are deja un constructor: Exception(String message)
//care stocheaza mesajul erorii in obiectul exceptiei
//deci super(m) inseamna : apelează constructorul clasei părinte Exception și trimite mesajul m
// asa, pot face : e.getMessage() (in catch) si o sa imi returneze mesajul trimis de mine
//daca nu pun super(m) : mesajul nu ar fi salvat in exceptie, deci e.getMessage() ar returna null


//aici am 2 clase: in java pot avea mai multe clase in acelasi fisier,dar doar una poate fi public,restul sunt auxiliare

//in java,nu exista main separat de clasa- main este doar o metoda din interiorul unei clase
//cand aveam main si animal: 2 clase diferite- una pt logica(Animal) si una pt rulare(Main)
//aici am o sg clasa care contine:met main,alte metode
//ex:public class Test {
//
//    // metoda normală
//    public static void hello() {
//        System.out.println("Salut");
//    }
//
//    // metoda principală
//    public static void main(String[] args) {
//        hello();
//    }
//}
