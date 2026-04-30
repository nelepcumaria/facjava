package inheritance;  //pachetul in care sunt organizate clasele
//acelasi pachet ca Main, deci Main poate vedea clasele package-private (non-public) din acelasi package

//clasa PARINTE
//aceasta clasa contine atribute si metode care vor fi mostenite de alte clase
// orice clasa in Java mosteneste implicit clasa Object

public class Animal {
    //vizibile doar in acelasi package (inheritance)=>fara pubic : vizibil doar in inheritance
    String name;
    int age;
//metoda a clasei Animal(fiecare animal va putea face un sunet);
// adica copiii (Dog, Cat) pot mosteni metoda, dar pot si sa o suprascrie (override)
       void sound(){
        System.out.println("Animal makes a sound");
    }

    //constructor gol; construct este apelat cand se creeaza un obiect
    //Daca tu NU ai fi scris niciun constructor in Animal, Java iti genera automat unul default
    public Animal(){}
    //constructor cu parametri
    //folosim this pt a face referire la variabilele clasei
    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

//CLASA COPIL
//DOG mosteneste ANIMAL
//folosim cuvantul 'extends' pt mostenire
//Dog va avea automat variabilele name si age si met sound
//'implements' inseamna ca aceasta clasa impelmenteaza o interfata
class Dog extends Animal implements Ibehaviour{
    //creeaza un Dog fara sa seteze nimic
    //super() : apeleaza constr default din Animal
    //apoi s ar fi continuat cu corpul lui Dog(), dar aici e gol
    public Dog()  //constructor gol
    {
        super();  //'super' apeleaza constructorul clasei parinte(Animal)
    }
    //constr cu param
    public Dog(String name, int age)
    {//apeleaza constr cls Animal,astfel initializam variabilele din cls parinte
        super(name,age);
    }
    //suprascriere(override)
    //metoda exista deja in cls parinte,dar aici schimbam implementarea
    void sound(){
        System.out.println("Dog barks");
    //apelam si met din cls parinte
    //'super' se refera la cls parinte
        super.sound();//forteaza apelul metodei din parinte (Animal.sound()), chiar daca ai override in copil
    }

    @Override  //spune compilat ca aceasta met suprascrie o met existenta(din interfata sau cls parinte)
    public void breath()
    {// aceasta metoda vine din interfata Ibehaviour
     // daca o clasa implementeaza o interfata, trebuie sa implementeze metodele ei
        System.out.println(); //met nu face momentan nimic
    }
}
//alta clasa copil;Cat mosteneste Animal
class Cat extends Animal
{// suprascriere metoda sound
    // implementare diferita fata de clasa parinte
    void sound(){
        System.out.println("Cat makes meow");
    }//suprascrie sound() fara super.sound()
    //deci daca chemi sound() pe un Cat, vezi doar mesajul de aici
}

//!! 3 concepte mari din OOP:
// Moștenirea (extends)
// Override (suprascriere)
// Interfețe (implements)


//cand folosesc INTERFETELE??

//1)Când vrei să definești un “contract”
////O interfață spune:orice clasă care o implementează TREBUIE să aibă aceste metode
////Exemplu: interface Ibehaviour {  void breath();}
//Orice clasă care face: class Dog implements Ibehaviour
//este obligată să aibă:public void breath()

//2)Când mai multe clase trebuie să aibă același comportament
//Exemplu:Dog,Cat,Fish,Bird   //Toate respiră, dar în mod diferit.
//Atunci faci:interface Ibehaviour { void breath();}
//și fiecare clasă implementează metoda în felul ei.

//3)Când vrei să ai “moștenire multiplă de comportament”
//Java NU permite:class Dog extends Animal, Machine
//Nu există moștenire multiplă.Dar poți face:
//class Dog extends Animal implements Ibehaviour, Runnable
//Deci: 1 clasă părinte,mai multe interfețe

//Un exemplu foarte bun: interface Flyable
//poate fi implementată de: Bird,Airplane,Drone
//Nu au același părinte, dar toate pot zbura.

//Diferența simplă:
//EXTENDS: moștenești cod existent
//ex: class Dog extends Animal   //Dog primește:name,age,sound()
// IMPLEMENTS : promiți că vei implementa metode
//ex: class Dog implements Ibehaviour  //Trebuie să scrii: breath()


//SUPER  in Java înseamnă :referință către clasa părinte
//Adică poți folosi super ca să accesezi:
//constructorul,metodele,atributele  clasei părinte

//apare in constr cu param pt ca Dog mosteneste variabilele,dar
//nu initializeaza automat constr cu param de aia scriu super(nume,varsta)
//care inseamna;apeleaza constr cls Animal care seteaza numele si varsta
//puteam fara super ci cu this,dar mai corect e sa lasi cls parinte sa si gestioneze propriile variabile

//super() in constr fara param inseamna ca apeleaza constr gol din Animal
//Dar de fapt Java îl apelează automat, deci această linie nici nu era obligatorie.

//super pt metode si anume super.sound() apeleaza met sound din cls Animal
//Deci outputul ar fi:Dog barks    Animal makes a sound
//deci super pt cand vrei sa folosesti implemnatrea cls parinte
//sau sa extinzi comportamentul ei(Dog adauga comportam nu il inlocuieste complet)

//Diferența dintre this și super
//this: se referă la obiectul curent
//ex:this.name = name;
//super: se referă la clasa părinte
//ex:super(name, age);

//Un lucru important la examene
//Dacă clasa părinte nu are constructor gol, atunci trebuie obligatoriu să folosești super.
//Exemplu:class Animal {public Animal(String name){}}
//Atunci în Dog trebuie: public Dog(){super("Rex");}  altfel codul nu compilează.

