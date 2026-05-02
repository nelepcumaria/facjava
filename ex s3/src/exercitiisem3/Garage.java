package exercitiisem3;
//ex7: creez o cls Garage,unde Vehicle=un vehicul, Car,Motorcycle,Truck=tipuri de vehicule
//iar Garage=locul in care tii mai multe vehicule, deci Garage trb sa stie:
//ce vehicle are,cate are,sa caute unul dupa id,sa il inchirieze,sa il returneze,sa arate ce e liber,sa arate ce trb dus la service,sa calculeze un pret

public class Garage {
    //Vehicle[]: vector de obiecte de tip Vehicle,adica un sir de pozitii in care putem pune vehicule
    //ex:fleet[0]=un Car,fleet[1]=un Motorcycle,fleet[2]=un Truck; desi vect e de tip vehicle[] el poate tine Car,.. pt ca toate mostenesc Vehicle
    private Vehicle[] fleet;  //fleet="flota" de vehicule adica totalitaea vehiculelor din garaj
    private int size;  //spune cate vehicule sunt efectiv adaugate in garaj si e diferit de fleet.length
//diferenta: fleet=new Vehicle[10] atunci fleet.length=10 adica vect are 10 locuri,dar daca ai adaugat doar 3 vehicule atunci size=3
//fleet.length=capacitatea maxima  si size=cate vehicule ai pus pana acum

    public Garage(int capacity)  //se apeleaza cand creez un obiect Garage:  Garage g=new Garage(10);
    {//capacity=nume ales pt parametru si inseamna capacitatea maxima a garajului adica cate vehicule pot incapea in vector
        //new Garage(10) insemana ca garajul poate tine maxim 10 vehicule(puteam sa ii zic si int n sau int maxVehicles)
        fleet = new Vehicle[capacity]; //creez un vector de vehicule cu nr-ul de locuri = cu capacity
        //fac asta in constructor pt ca atunci cand creez un garaj,trb sa decid din start cat de mare este
        size = 0;//la inceput nu am niciun vehicul adaugat
    }

    public void add(Vehicle v) //met primeste un param de tip Vehicle cu nume v; unde v=vehicul pe care vrem sa il adaugam in garaj
    //ex de apel:  garage.add(new Car("C1", "BMW", 200, 9000, false, 4));  Atunci acel Car(...) devine parametrul v.
    { //verifica daca garajul este plin; size=cate vehicule ai deja;fleet.length=cate locuri maxime are vectorul; daca sunt = inseamna ca nu mai e niciun loc liber
        if (size == fleet.length) {//daca vect are 10 locuri si deja ai 10 vehicule atunci sunt = si afisez mesaj
            System.out.println("Garage is full.");
            return;  //iese imediat din metoda,adica nu mai continua restul codului
        }
//verifica daca exista deja un vehicul cu acelasi id
//v.getId()->luam id-ul vehicului pe care vrem sa il adaugam
        //findById(..) e o metoda care cauta in garaj un vehicul cu acel id,daca il gaseste,retuneaza obiectul,altfel returneaza null
        if (findById(v.getId()) != null) //!-null: am gasit deja un vehicul cu acest id,deci nu mai am voie sa mai adaug inca unul cu acelasi id,pt ca id-ul trb sa fie unic
        {
            System.out.println("Duplicate id.Vehicle not added");
            return;
        }
        //punem vehiculul v pe prima poziie libera din vector
        fleet[size] = v; //pt ca size arata exact cate pozitii sunt deja ocupate
        //daca size=3 insemana ca sunt ocupate fleet[0],fleet[1],fleet[2] deci urm poz libera e fleet[3] deci acolo adaugam
        size++;  //marim size cu 1 pt ca avem un vehicul nou in garaj,daca nu scriu asta,urm vehicul ar fi scris peste aceeasi pozitie

    }

    public Vehicle findById(String id)
    {  //met care returneaza un obiect de tip vehicle se numeste findById; ea cauta un vehicul dupa id
        for (int i = 0; i < size; i++)  //parcurge toate vehiculele aduagate pana la size pt ca poate vect are 10 locuri,dar noi am pus doar 3 vehicule,nu ne intereseaza spatiile goale
        { //luam vehiculul curent fleet[i],ii luam id-ul: .getId() si il comparam cu id-ul cautat;  daca sunt = am gasit vehiculul
            //de ce folosim .equals() si nu == pt ca la string comparam continutul,nu adresa de memorie
            if (fleet[i].getId().equals(id))
            {
                return fleet[i];  //daca l-am gasit returnam direct obiectul
            }
    }
    return null;  //daca am terminat toata cautarea si nu am gasit nimic,intoarcem null,asta inseamna ca nu exista vehicul cu acel id
}
//logica acestei met: 1)mă uit prin toate vehiculele din garaj   2)compar id-ul fiecăruia cu cel căutat
//3) dacă găsesc unul, îl returnez  4)dacă nu găsesc nimic, returnez null

public void rentById(String id)
{ //cautam vehiculul cu acel id,rezultatul il salvam in variabila v
    Vehicle v=findById(id);  //unde v poate fi un obiect valid,daca l-am gasit sau null daca nu exista
    if (v == null)
     {//daca vehiculul nu exista,nu avem ce inchiria,afisam mesaj si iesim din metoda
        System.out.println("Vehicle not found");
        return;
    }
    try  //incercam sa apeleam met rent() de pe obiect
  //de ce incercam? pt ca met rent() poate arunca o err daca vehiculul e deja inchiriat(ex din vehicle)
    {
        v.rent();
        System.out.println("Vehicle " + id + " rented successfully.");
    }catch (RuntimeException e)  //daca apare o err,o prindem si afisam mesajul ei
     //ex: daca vehiculul era deja inchiriat,vei veddea: Vehicle is already rented
    {
        System.out.println(e.getMessage());
    }
    //logica met: 1) caut vehiculul dupa id 2)daca nu exista,spun asta
    //3)daca exista,incerc sa il inchiriez  4)daca apare o err,o afisez
}

public void returnById(String id,int driveKm)
{
    Vehicle v=findById(id);

    if(v==null)
    {
        System.out.println("Vehicle not found.");
        return;
    }

    try
    {
        v.returnVehicle(driveKm);
    System.out.println("Vehicle"+id+"returned successfully");
    }catch(RuntimeException e)
    {
        System.out.println(e.getMessage());
    }
}
//met: 1)cauta vehiculul dupa id   2)daca nu exista,afiseaza mesaj
    //3)daca exista,incearca sa-l returneze  4)transmite si nr-ul de km parcursi
//de ce trimitem driveKm? pt ca la returnare trb: sa adaugam km la mileage si sa setam rented=false


    public void printAvailable()
    {
        System.out.println("Available vehicles: ");
        for(int i=0;i<size;i++)
        {  if(!fleet[i].isRented())  //daca vehiculu nu e inchiriat
        {//isRented() intoarce true sau false si ! inseamna not
            System.out.println(fleet[i]); //afiseaza obiectul
        }
        }
    }

 public void printNeedsService()
 {//afiseaza vehiculele care trb duse la service
     System.out.println("Vehicles that need service:");
//aici apare polimorfismul:pt fiecare elem din vector,Java apeleaza met corecta:
 //daca obiectul este Car,foloseste regula de la Car ; la fel si pt Motorcycle si Truck
     for(int i=0;i<size;i++)
     {
         if(fleet[i].needsService())
         {
             System.out.println(fleet[i]);
         }
     }
 }


public void printRentalEstimate(String id,int days)
{
    Vehicle v=findById(id);

    if (v == null) {
        System.out.println("Vehicle not found.");
        return;
    }

    System.out.println("rental estimate for "+ id + "for "+days + "day is " + v.rentalPrice(days));
}
//calculeaza si afiseaza pretul pt un vehicul,pe un anumit nr de zile
//de ce merge cu Vehicle? pt ca rentalPrice(days) e abstracta in Vehicle,dar implementeaza in fiecare cls copil
//deci java stie sa cheme met corecta,in fct de tipul real al obiectuli

}

//important de retinut
//Am folosit capacity pentru că atunci când creezi garajul trebuie să spui câte vehicule poate ține.
//Exemplu: Garage g = new Garage(10); înseamnă: garajul are 10 locuri.
//size: Este contorul vehiculelor adăugate
//fleet: Este vectorul care ține obiectele.
//findById: Este baza tuturor metodelor, pentru că celelalte caută întâi vehiculul.
//try-catch: Îl folosim ca să nu crape programul când apare o eroare.
//Despre polimorfism: Garage lucrează cu Vehicle, dar în vector sunt de fapt:
//Car, Motorcycle, Truck  și Java apelează automat metoda potrivită pentru fiecare.