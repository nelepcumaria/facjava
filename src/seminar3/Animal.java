package seminar3;
//clasa utilitară din Java care ne ajută să generăm hashCode mai ușor
import java.util.Objects;

public class Animal {
    //atribute comune pt toate animalele
    String name;
     int age;
    //met generala pt toate animalele
    void sound(){
        System.out.println("Animal makes a sound");
    }
    public Animal(){};
    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

class Dog extends Animal implements Ibehaviour{

    public Dog(){
        //apeleaza constr gol din cls parinte(Animal)
        super();
    }
    public Dog(String name, int age){
        //apelează constructorul din Animal și setează name și age
        super(name,age);
    }
    @Override
    void sound(){
        System.out.println("Dog barks");
        super.sound(); //apelam si met din cls parinte
    }
     //met din interfata-obligatoriu de implementat!!!
    @Override
    public void breath() {
        System.out.println();
    }

    //metoda toString ne spune cum va fi afișat obiectul când îl printăm
    //ex: System.out.println(dog1);
    @Override
    public String toString() {
        return "Dog{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }

    //equals() verifică dacă două obiecte sunt considerate egale
    //object o= primul caine(primul obiect comparat),this cel de-al doilea param(obiect crt)
    //==->pt primitive(int,float,etc)
    //pt obiecte(if objects)->compare=> compara adrese de memorie
    @Override
    public boolean equals(Object o){
        //verif daca cele 2 obiecte  au aceeasi adresa de memorie
        if (this == o) return true;  //this=d  //o=d2

        //verificam ca obiectele pe care le comparam sunt de acelasi tip
        //adica daca obiectul primit este de tip Dog
        //daca nu este->nu pot fi egale
        if (!(o instanceof Dog)) return false;

        Dog d = (Dog) o;  //cast-modul in care transform un obiect generic("o") in ceva mai exact(intr un obiect de tip Dog)
        // pt ca altfel nu putem accesa pt 'o' varsta si numele(pt ca el vine ca param pur si simplu Object)

        //compar daca varsta primului obiect e egala cu cea de-al doilea la fel si pt nume
        return this.age == d.age && this.name.equals(d.name);  //retuneaza not the same object ca sunt varste diferite,returneaz true daca ambele conditii sunt egale
    }
//cand suprascriu equals() trebuie sa suprascriu si met hasCode!!

    @Override
    public int hashCode() {
        //Objects.hash creează un cod numeric pe baza atributelor
        //dacă două obiecte sunt egale (equals) -> trebuie să aibă același hashCode
        return Objects.hash(name, age);
    }
}

class Cat extends Animal{
    void sound(){
        System.out.println("Cat makes meow");
    }
}


//clasa Horse mosteneste Animal
//implementeaza 2 interfete(1.Ibehaviour 2.Comparable(pt compararea obiecetelor))
class Horse extends Animal implements Ibehaviour, Comparable<Horse> //pt a compara liste
{
    //constanta
    //final->nu mai poate fi modificata
    public final String CONSTANTA = "string";
    public Horse(){};

    public Horse(String name, int age){
        super(name,age);
    }

    @Override
    public void sound(){
        System.out.println("Horse sound");
    }

    @Override
    public void breath() {
        System.out.println("Horse breaths");
    }

    //metodă din interfața Comparable
    //ne permite să comparăm două obiecte Horse
    @Override
    public int compareTo(Horse o) {
        //comparăm numele celor doi cai(ii ordoneaza alfabetic)
        //this.name = numele obiectului curent
        //o.name = numele celuilalt obiect
        return this.name.compareTo(o.name);  //compar doar numele cailor
        //identice:0 altfel:-3
    }

    /*   compareTo returnează:

        0  -> dacă sunt egale
        <0 -> dacă this este mai mic
        >0 -> dacă this este mai mare
        ex:"Ana".compareTo("Ion") -> negativ
            "Ion".compareTo("Ana") -> pozitiv
        */
}

//lucruri noi in acest seminar:
//1)equals: compara cele 2 obiecte
//ex: Dog d1 = new Dog("Rex",3);  si Dog d2 = new Dog("Rex",3);
//System.out.println(d1.equals(d2));  ->true
//chiar dacă sunt obiecte diferite în memorie.

//2)hashCode(): Java folosește asta în:
//HashMap,HashSet,HashTable
//Regulă importantă:dacă equals() este true,hashCode trebuie să fie același


//final
//in ex meu inseamna ca val variab nu mai poate fi schimbata dupa initialziare
//Exemplu:Horse h = new Horse();    h.CONSTANTA = "altceva";   err
//Deci:CONSTANTA = "string",va rămâne mereu "string"

//final pe o met : ex: public final void sound(){}
//înseamnă: metoda nu mai poate fi suprascrisă (override) în clasele copil.
//final pe o clasă: ex: final class Animal {}
//înseamnă: nimeni nu mai poate crea o clasă copil.
//Deci asta nu ar mai fi permis: class Dog extends Animal  err


//de ce compareTo() returneaza int si nu boolean
//compareTo() nu verifică doar egalitatea. El stabilește ordinea între obiecte.
//Adică răspunde la întrebarea: Care obiect este mai mare sau mai mic?
//daca ar fi fost boolean met ar fi fost boolean compareTo() si putea spune true sau false iar Java
//are nevoie de asta pt sortare

//compareTo() pt String ,java compara litera cu litere (A vs I)
//A are cod ASCII mai mic → rezultat negativ.


//scriem  Comparable<Horse>  și nu doar: Comparable
//Pentru că spunem Java: această clasă se poate compara doar cu Horse

//de ce a fost nevoie sa pun comparable ca si interfata
//pot scrie met in clasa,dar java nu ar sti ca pbiectele se pot compara intre ele
//daca scriu doar met.met o sa existe dar nu stie ca trb sa o foloseasca
//cand o pun ca interfata Comparable<Horse> ii spui lui Java ca aceasta clasa stie sa se
//compare cu alte obiecte Horse si atunci Java cere obligatoriu met compareTo()

