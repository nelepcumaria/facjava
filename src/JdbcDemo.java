import java.sql.*; //tot ce am nevoie pt JDBC- Connection,Statement,PreparedStatment,ResultSet,DriveManger.  Steluta * inseamna :importa tot din pachetul java.sql"

import org.h2.tools.Server; //porneste o interfata web(ca un mini site)
                         //o deschizi in browser: http://localhost:8082
//importa clasa Server din libraria H2.Aceasta iti permite sa pornesti o consola web vizuala unde poti vedea baza de date in browser.

//JDBC:Java se conecteaza la o baza de date si trimite comenzi SQL; este "traducatorul" dintre java si baza de date
//cand in java scrii:
//Connection connection=DriveManger.getConnection(URL,USER,PASSWORD) - asta insseamna Java,conecteaza te la baza mea de date
//dupa ce am conexiunea,poti trimite SQL: create table/insert/select/update/delete


//programul meu:
//1.porneste o baza de date/consola (H2)
//2.se conecteaza la ea
//3.creeaza  tabela students
//4.adauga 3 studenti
//5.citeste/afiseaza toti studentii
//6.modifica email ul studentului cu id 2
//7.afiseaza din nou
//8.sterge studentul cu id 1
//9. afiseaza din nou
//10.asteapta ENTER ca programu sa nu se inchida imediat


public class JdbcDemo
{
    //URL-ul de conectare la baza de date             H2 o baza de date mica
    //jdbc->folosesc JDBC   h2->baza de date H2    mem:testdb->baza se numeste testdb e in RAM,adica in memorie(nu pe disc)
    //!baza de date NU se salveaza pe PC;dispare cand se opreste programul
    //DB_CLOSE_DELAY=-1 tine baza deschisa cat ruleaza programul(altfel s-ar inchide cand nu mai are nicio conexiune)
    //deci daca rulezi programul iar,tabelul se creeaza din nou de la 0

    //datele de conectare: URL=unde e baza de date  USER=utilizator  PASSWORD=parola
    private static final String URL = "jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1";

   //la H2,userul default este 'sa' iar parola e goala-e standard
    private static final String USER = "sa";
    private static final String PASSWORD = "";

    public static void main(String[] args) {
        try {//aici pot aparea erori:
            //ex: portul 8802 poate fi ocupat; conexiunea la baza de date poate esua; SQL-ul poate fi gresit; System.in.read() poate da eroare

            //PORNIREA server web/ PORNIREA CONSOLEI H2
            //porneste un server web  pe port 8082(creeaza interfata grafica)
            //Server.createWebServer=apelezi o met statica din clasa Server. Ea creeaza un server web pt consola H2
            //daca deschizi: http://localhost:8082 in browser in timp ce programul ruleaza,poti vedea si interactiunea vizual cu baza de date
            Server webServer = Server.createWebServer("-webPort", "8082", "-tcpAllowOthers").start(); //tcp..ca sa fie vizualizata de java
            System.out.println("H2 Console started at: http://localhost:8082");  //UI-ul care ne ajuta sa ne uitam in bd-e o pagina HTML care e servita local,e configurata sa poata avea un port

            //CREAREA CONEXIUNII LA BAZA DE DATE
            //un obiect Connection: este legatura activa dintre Java si baza de date:  Java ⇄ Connection ⇄ Database. Prin aceasta conexiune trimiti conexiuni SQl
            //DriverManager.getConnection(..)-creeaza o conexiune la baza de date folosind URL,user si parola
            //Connection e o resursa care trb inchisa
            // try(..)-garanteaza ca la final conexiunea se inchide automat,chiar daca apare o err
            try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD))  //incearca sa ruleze o comanda f sensibila adica conectarea la bd,folosim try with resources;in() e comanda f sensibila
            {
                System.out.println("Connected to H2 in-memory database.\n");

                createTable(connection); //apeleaza metoda care creeaza tabela students
                //ii dai conexiune la baza de date
                //pt ca met trb sa execute SQL in baza de date; fara conexiune,nu are prin ce sa comunice cu baza


                //insereaza 3 studenti in baza de date
                insertStudent(connection, "Alice Johnson", "alice@example.com");
                insertStudent(connection, "Bob Smith", "bob@example.com");
                insertStudent(connection, "Carol Davis", "carol@example.com");

                System.out.println("=== ALL STUDENTS AFTER INSERT ===");
                printAllStudents(connection);

                updateStudentEmail(connection, 2, "bob.smith@school.com");
                System.out.println("\n=== ALL STUDENTS AFTER UPDATE ===");
                printAllStudents(connection);

                deleteStudent(connection, 1);
                System.out.println("\n=== ALL STUDENTS AFTER DELETE ===");
                printAllStudents(connection);

                System.out.println("\nOpen the H2 console in your browser!");
                System.out.println("JDBC URL: " + URL);
                System.out.println("User: sa (no password)");
                System.out.println("\nPress ENTER to exit...");
                System.in.read();//consola merge doar cat programul inca ruleaza,de asta exista linia asta
                //Programul se oprește și așteaptă să apeși Enter.
                // Pentru că dacă programul s-ar termina imediat, baza de date in-memory ar dispărea înainte să poți vedea ceva în consolă la localhost:8082.
                // Această linie îți dă timp să deschizi browserul și să explorezi.
                //ENTER=EXIT PROGRAM,ce e  interesant e inainte
            }

        } catch (Exception e) {
            e.printStackTrace(); //afiseaza eroarea completa in consola;  e.printfStackTrace() imi arata ce err a aparut,unde a aparut(linie,clasa)
        }
    }

    //!!toate met au obiectul de conecatre: connection-containerul care tine toate comenzile pe care le trimitem bazei de date

    //creeaza tabela: |id|name|email|
    private static void createTable(Connection connection) throws SQLException
    { //primeste ca parametru conexiunea la baza de date
        //metoda poate arunca o err SQL(SQL gresit,tabela deja existenta,conexiune invalida)
        //in loc sa tratezi err aici cu try-catch,o pasezi mai sus catre main

        //aici construiesti comanda SQL sub forma de text
        String sql = """
            CREATE TABLE students (
                id INT AUTO_INCREMENT PRIMARY KEY,   //id- numar : completaza automat 1,2,3.. si e cheia principala
                name VARCHAR(100) NOT NULL,          //name-text de maxim 100 caractere nu are voie sa fie gol
                email VARCHAR(100) NOT NULL         //email-text  si este obligatoriu
            )
            """;
        //"""...""" e un text block din Java modern-permite string-uri pe mai multe linii; sa nu mai trebuiasca sa punem de 3 ori "

        //aici se executa comanda SQL
        try (Statement statement = connection.createStatement())
        { //Statement e folosit pt SQL-uri fara parametri variabili , e obiectul care trimite o comanada SQL catre baza de date
            statement.execute(sql); //executa SQL-ul
            //execute()=met generala,merge pt comenzi CREATE,ALTER,DROP
            System.out.println("Table 'students' created.");
        }
        //din nou try-with-resources ca sa se inchida automat
    }

    private static void insertStudent(Connection connection, String name, String email) throws SQLException {
        String sql = "INSERT INTO students (name, email) VALUES (?, ?)";
 //semenle de intrebare ? sunt palceholdere-valori care vor fi completate dinamic ulterior,prin ps.setString

         try (PreparedStatement ps = connection.prepareStatement(sql))
         {//PreparedStatment e folosit cand ai parametri variabili ca name si email(acei ?)-pt insert update delete
            ps.setString(1, name);  //completeaza primul ? cu name
            ps.setString(2, email);  //si al doilea ? cu email
             //in JDBC, indexul incepe de la 1,nu de la 0(spre deosebire de array-uri in Java) adica primul ?=1 si al doilea?=2

             //executarea inserarii
            ps.executeUpdate(); //executa comanda SQL
             //execeuteUpdate()=pt INSERT,UPDATE,DELETE adica pt comenzi care schimba ceva in baza de date
             //returneaza un int,numarul de randuri afectate

            System.out.println("Inserted: " + name);
        }
    }

    //met citeste toti studentii
    private static void printAllStudents(Connection connection) throws SQLException {
        String sql = "SELECT id, name, email FROM students ORDER BY id";

        try (PreparedStatement ps = connection.prepareStatement(sql);

             //executarea select-ului
             ResultSet rs = ps.executeQuery()) //2 resurse in acelasi try-with-resources
        { //executeQuery() e folosit pt SELECT-operatii care citesc date
            //returneaza un ResultSet,care e practic un cursor cae parcurge randurile rezultate
            //deci ResultSet este rezultatul unui SELECT

            while (rs.next()) //parcurge fiecare rand din ResultSet
            { //rs.next() avanseaza urmatorul rand si returneaza true daca exista
                //la inceput cursorul e pozitionat inainte de primul rand,deci primul next() il adduce la primul rand, cand nu mai exista randuri returneaza false

                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getString("email")
                );
                //pt fiecare rand,extrage valorile coloanelor dupa numele coloanei
                //.getInt() pt numere
                //.getString() pt text
            }
        }
    }

    //met primeste: studentul pe carvrei sa-l modifici
    //new Email: emailul nou
    private static void updateStudentEmail(Connection connection, int id, String newEmail) throws SQLException {
        String sql = "UPDATE students SET email = ? WHERE id = ?";     //conteaza ordinea ?  : primul ? ->email si al doilea ? ->id
        //actualizeaza emailul doar pt studentul cu id-ul specificat
        //WHERE e esential - fara el ar actualiza toti studentii!!

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, newEmail);   //nu conteaza ordinea in care scriu liniile,ci indexul,puteam si setInt si apoi setString,dar doar daca pastrez indexul corect
            ps.setInt(2, id);            //!! Numarul(1,2,3..) =pozitia ? in SQL,NU ordinea liniilor din cod

            ps.executeUpdate(); //executa modificarea
            System.out.println("Updated student id " + id);
        }
    }

    private static void deleteStudent(Connection connection, int id) throws SQLException {
        String sql = "DELETE FROM students WHERE id = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);

            ps.executeUpdate();
            System.out.println("Deleted student id " + id);
        }
    }
}



//STATEMENT, PREPARED STATEMENT, RESULT SET
// 1.Statement -> folosit pt SQL simplu, fara parametri(fara valori variabile):
//      Statement statement = connection.createStatement();
//      statement.execute(sql);
//  Exemplu: CREATE TABLE students (...)

// 2.PreparedStatement -> folosit pt SQl cu valori variabile:
//      PreparedStatement ps = connection.prepareStatement(sql);
//      ps.setString(1, name);
//      ps.setString(2, email);
//  Exemplu:  INSERT INTO students (name, email) VALUES (?, ?)

// 3.ResultSet -> folosit pt rezultatul unui SELECT atunci cand citesti date
//      ResultSet rs = ps.executeQuery();
//      while (rs.next()) {
//               ...
//      }


//EXECUTE, EXECUTE UPDATE, EXECUTE QUERY
   /* CREATE TABLE → execute(sql)
        INSERT       → executeUpdate()
        UPDATE       → executeUpdate()
        DELETE       → executeUpdate()
        SELECT       → executeQuery()*/


