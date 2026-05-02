package exercitiisem3;

public class Main
{
    public static void main(String[] args)
    {
       // Vehicle[] vehicles=new Vehicle[4];
        //ex8) nu  mai e suficinet sa fac doar asta
        //acum trebuie sa:  creezi un Garage , adaugi minim 5 vehicule
        //inchiriezi 2 , afișezi ce e disponibil
        //afișezi ce trebuie dus la service , afișezi estimări de preț
        //returnezi vehicule , demonstrezi și equals() pentru 2 mașini

        /* pt ex 1-4
        vehicles[0]=new Car("BMW",200,4);
        vehicles[1]=new Motorcycle("audi",80);
        vehicles[2]=new Truck("Dacia",100);
        vehicles[3]=new Car("Renault",150,4);

        vehicles[0].move();
        vehicles[1].move();
        vehicles[2].move();
        vehicles[3].move();

       //sau
       // Car c1 = new Car("BMW", 200, 4);
       // Car c2 = new Car("BMW", 200, 4);
        //if (c1.equals(c2)) {System.out.println("The cars are the same");
        // else {System.out.println("The cars are not the same");}


        if(vehicles[0].equals(vehicles[3]))
        {
            System.out.println("they are the same");

        }
        else {
            System.out.println("they are not the same");
        }*/


        //pt ex8
        //cream un garaj care poate tine maxim 10 vehicule
        Garage garage=new Garage(10);

        //cream 5 vehicule diferite; fiecare are:
        //id,brand,speed,mileage,rented,plus atrib specific cls

        Vehicle v1=new Car("C1","Bmw",200,9000,false,4);
        Vehicle v2=new Car("C2","Audi",180,12000,false,2);
        Vehicle v3 = new Motorcycle("M1", "Yamaha", 150, 5000, false, true);
        Vehicle v4 = new Motorcycle("M2", "Honda", 140, 7000, false, false);
        Vehicle v5 = new Truck("T1", "Volvo", 110, 16000, false, 5000);

        //adaugam vehiculele in garaj
        garage.add(v1);
        garage.add(v2);
        garage.add(v3);
        garage.add(v4);
        garage.add(v5);

        //1)demonstrare polimorfism: chiar daca vect e de tip vehicle
        //in el se afla obiecte de tip Car,Motorcycle,Truck
        //java va apela met move() potrivita t fiecare obiect

        System.out.println("polimorfism dem:");

        Vehicle[] vehicles=new Vehicle[5];
        vehicles[0] = v1;
        vehicles[1] = v2;
        vehicles[2] = v3;
        vehicles[3] = v4;
        vehicles[4] = v5;

        for(int i=0;i<vehicles.length;i++)
        {
            vehicles[i].move();
        }

    //2)rent 2 vehicles
    //inchiriem dupa id,folosim met din Garage

        System.out.println("RENT 2 VEHICLES:");

        garage.rentById("C1");
        garage.rentById("M1");

        //3)afisam vehiculele disponibile-acestea sunt vehiculel care nu sunt inchiriate
        garage.printAvailable();


        //4) afisam ce vehicule au nevoie de service
        // aici Java foloseste needsService() din fiecare subclasa
        // Car -> 10000 km; Motorcycle -> 6000 km;  Truck -> 15000 km
        garage.printNeedsService();

        // 5) afisam estimari de pret
        // calculam pretul de inchiriere pentru cateva vehicule
        garage.printRentalEstimate("C1", 3);
        garage.printRentalEstimate("M1", 2);
        garage.printRentalEstimate("T1", 5);

        //6) returnam vehiculele inchiriate
        //la returnare trb sa dam si nr de km parcursi
        System.out.println("RETURN VEHICLES:");

        garage.returnById("C1", 300);
        garage.returnById("M1", 120);


        //7) afisam din nou vehiculele disponibile
        //dupa returnare,vehiculele ar trb sa fie din nou disponibile
        garage.printAvailable();

        //8) demonstram equals() pt 2 masini
        // cerinta 4 spune sa comparam 2 masini prin equals()

        Car c1 = new Car("X1", "BMW", 200, 1000, false, 4);
        Car c2 = new Car("X1", "BMW", 200, 1000, false, 4);

        if (c1.equals(c2)) {
            System.out.println("The 2 cars are equal.");
        } else {
            System.out.println("The 2 cars are not equal.");
        }
    }

}
