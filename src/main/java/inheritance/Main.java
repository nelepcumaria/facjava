package inheritance;

public class Main {
    public static void main(String[] args) {  //met principala a proiectului,orice am face trb sa treaca pe aici

        Dog a;  //declar  o variabila de tip Dog
        //momentan nu am creat obiectul,este doar o referinta
        a = new Dog();
        //cream un obiect de tip Dog
        //se apelaza constr Dog(),dar inainte de Dog(), Java trebuie sa ruleze constructorul parintelui (Animal);
        // new- aloca mem pt obiect
        a.sound();
        //apelez met sound a obiect a
        //pt ca a e de tip Dog se va executa met sound() din cls Dog    `

//metoda sound() din Dog a fost apelată
//apoi super.sound() a apelat metoda din Animal


        //chat:
        Cat c = new Cat();
        c.sound();
     //creeaza obiectul,apeleaza met,cauta in Cat,daca nu gaseste cauta in Animal
    //cum in Cat exista metoda,java se opreste aici

        Animal a3 = new Dog();
        a3.sound();
     //Animal a3 este variabila de tip Animal
     //adica poate contine obiecte de tip Animal sau clase derivate(dog,cat)
     //se creaza un obiect de tip dog dar se salveaza intr o variab de tip animal
      //java nu se uita la tipul variabilei ci la tipul obiectului real si anume dog(POLIMORFISM)

        Animal a1 = new Dog();
        Animal a2 = new Cat();

        a1.sound();
        a2.sound();


        Dog d = new Dog();  //cream un obiect de tip Dog
        Animal a4 = d;
        //// variabila a este de tip Animal
        //// dar obiectul real din memorie este Dog
        a4.sound();

    }
}
