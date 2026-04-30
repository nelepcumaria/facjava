package exceptions;

//erorile sunt evenimente catrastofale, probleme grave ale sistemului : OutOfMemoryError, StackOverflowError
//exceptiile pot fi gestionate de program
// !!nu opresc executia codului - exceptia opreste executia blocului try, dar nu opreste programul daca exista catch


//Throwable clasa parinte
//aici avem Errors si Exception(unchecked sau checked)

//        Throwable
//           |
//           |-- Error
//           |
//           |-- Exception
//                  |
//                  |-- RuntimeException (unchecked)
//                  |       |
//                  |       |-- NullPointerException
//                  |       |-- ArithmeticException
//                  |       |-- ArrayIndexOutOfBoundsException
//                  |       |-- IllegalArgumentException
//                  |
//                  |-- IOException
//                  |
//                  |-- SQLException
//                  |
//                  |-- ClassNotFoundException

//RunTimeExceptions(nu esti obligat sa le tratezi) sau CheckedExceptions(esti obligat sa faci try-catch sau throws)

//finally se executa mereu si avem nevoie de ea pt ca sunt anumite obiecte pe care le instantiem
//ex: ruleaza pe fundal(Scanner) si trb inchis(e o conexiune la consola)
//evitam memory leaks
//valabil si pt fisiere si bd


//e.getStackTrace: arata traseul executiei programului pana la momentul erorii
//este folosit pt debugging



import java.util.Scanner;


//arata exceptii deja existente in java: impartire la 0,input gresit,null,index gresit in array
//exceptie: o problema aparuta in timpul ruralii programului
//ex:  10/0 err matematica,apare ArithmeticException
//     Integer.parseInt("abc") nu poate transforma textul in numar,apare NumberFormatException
//     String name=null; name.length(); incerci sa folosesti un obiect care nu exista,apare NullPoinetrException


//cum functioneaza try-catch-finally
//structura este:
//try{ //aici punem codul care poate da err}
//catch(ExceptionType e){ //aici intra daca apare acea err}
//finally{ //aici intra mereu}

//java face urm lucru: 1) apare o exceptie  2)se uita la tipul exceptiei  3) cauta primul catch compatibil

public class ExceptionSeminar {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);  //creeaza un obiect care citeste input de la tastatura(ob folosit pt citirea de la tastatura)

        try {
            System.out.print("Enter first number: ");       //citeste o linie de text si incearca sa o transforme in int
            //scanner.nextLine() citeste textul introdus  si Integer.parseInt transf textul in nr intreg
            int a = Integer.parseInt(scanner.nextLine());  //daca scriu 10,e ok; daca scriu abc apare: NumberFormatException

            System.out.print("Enter second number: ");    //la fel citeste al doilea nr
            int b = Integer.parseInt(scanner.nextLine());

            int result = divide(a, b); //apeleaza metoda10

            System.out.println("Result: " + result); //daca impartirea merge,afisam rezultatul

            String studentName = null; //aici studentNume nu contine un obiect real,ci null
            printStudentName(studentName);

            int[] grades = {10, 9, 8};    //array-ul are doar pozitiile:0,1,2 dar tu ceri grades[5] =>apare ArrayIndexOutBoundsException
            System.out.println("Grade: " + grades[5]);


            //e: obiect de tipul exceptiei
        } catch (ArithmeticException e) {  //intru aici daca apare err matem cum ar fi :0
            System.out.println("Arithmetic error: " + e.getMessage()); //getMessage=metoda din clasa Throwable,ea returneaza mesajul intern al exceptiei
            //mesajele pt exceptii pot fi built-in sau puse de programator

        } catch (NumberFormatException e) {  //intru aici daca utiliz nu introduce un nr valid: "abc"
            System.out.println("Invalid number format.");
        } catch (NullPointerException e) { //intru aici daca folosim un obiect null
            System.out.println("Student name is missing.");
        } catch (ArrayIndexOutOfBoundsException e) {  //daca accesez o pozitie inexistenta din array
            System.out.println("Invalid array index.");
        } catch (Exception e) { //Exception=clasa parinte;catch general; prinde orice alta exceptie care nu a fost prinsa mai sus =>trb pus ultimul
            System.out.println("General error: " + e.getMessage());
        } finally { //se executa mereu,chiar daca apare err
            //roluri:inchidere fisiere,inchidere conexiuni,curatare resurse
            System.out.println("Program ended.");
            scanner.close(); //inchidem scanner-ul!!
        }

        System.out.println("Isi continua executia");
    }

    public static int divide(int x, int y) {  //met imparte 2 numere
        return x / y;
    }  //daca y=0 apare ArithmeticException ca nu poti imparti la 0

    public static void printStudentName(String name) {
        System.out.println("Student name length: " + name.length());  //met afiseaza lungimea numelui
    }
    //met incearca sa faca name.length() dar name e null,deci apare NullPointerException



   //!!intr un singur run nu apar toate exceptiile pt ca la prima exceptie aparuta in try,Java sare direct in catch si restul codului din try nu se mai executa
   //daca introduc: a=10 si b=0 atunci apare ArithmeticException la impartire si codul nu mai ruleaza; nu mai ajunge la studentName=null









//-custom exception class usage example
//    public static void addGrade(int grade) throws InvalidGradeException {
//
//        // validate grade before storing it
//        validateGrade(grade);
//
//        System.out.println("Grade successfully added: " + grade);
//    }
//
//    import java.util.Scanner;
//
//    public class StudentApp {
//
//        public static void main(String[] args) {
//
//            Scanner scanner = new Scanner(System.in);
//
//            try {
//                System.out.print("Enter grade: ");
//                int grade = scanner.nextInt();
//
//                addGrade(grade);
//
//            } catch (InvalidGradeException e) {
//                System.out.println("Error: " + e.getMessage());
//            }
//
//            scanner.close();
//        }
//
//        public static void validateGrade(int grade) throws InvalidGradeException {
//            if (grade < 1 || grade > 10) {
//                throw new InvalidGradeException("Grade must be between 1 and 10.");
//            }
//        }
//
//        public static void addGrade(int grade) throws InvalidGradeException {
//            validateGrade(grade);
//            System.out.println("Grade stored: " + grade);
//        }
//    }
}
