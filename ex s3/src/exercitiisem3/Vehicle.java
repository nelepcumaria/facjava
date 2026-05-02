package exercitiisem3;

import java.util.Objects;  //fara asta imi da err ca nu poate rezolva Objects de la linie 75

public abstract  class Vehicle
 {
    private String brand;
    private double speed;

    private String id;
    private int mileage;
    private boolean rented;



    public Vehicle(){}
    public Vehicle(String id,String brand,double speed,int mileage,boolean rented)
     {
        this.id=id;
        this.brand=brand;
        this.speed=speed;
        this.mileage=mileage;
        this.rented=rented;
     }

     public String getId() {
         return id;
     }

     public void setId(String id) {
         this.id = id;
     }

     public String getBrand() {
         return brand;
     }

     public void setBrand(String brand) {
         this.brand = brand;
     }

     public double getSpeed() {
         return speed;
     }

     public void setSpeed(double speed) {
         this.speed = speed;
     }

     public int getMileage() {

        return mileage;
     }

     public void setMileage(int mileage) {
         this.mileage = mileage;
     }


     public boolean isRented() {
         return rented;
     }

     public void setRented(boolean rented) {
         this.rented = rented;
     }

     //met de inchiriere
     public void rent()
     {  //pot scrie si: if(rented==true)
         if(rented) //daca rented este true adica vehiculul este deja inchiriat.arunca err
         {
             throw new RuntimeException("Vehicle is already rented."); //programul trb sa arunce o err daca conditia nu e valida
         }

         rented=true;  //vehiculul devine inchiriat(marchez vehiculul ca inchiriat)
     }
     //RuntimeException e o cls existenta in Java: care reprezinta o err care apare in timpul rularii(se afla in pachetul java.lang)
     //throw->arunca o err; new RuntimeException(..)->creeaza o err noua; mesajul din () explica ce s-a intamplat
     //daca programul ajunge aici,se opreste si afisez mesajul
     //2 tipuri de exceptii in java cea de sus si Checked exceptions -trb obligatoriu tratate cu try-catch,RuntimeExceptions nu sunt obligatoriu de tratat


     //met de returnare
     public void returnVehicle(int driveKm)
     {
        if(!rented)
        {
            throw new RuntimeException("vehicle is not rented");
        }
        if(driveKm <= 0)
        {
            throw new RuntimeException("Driven km must be greater than 0.");
        }

       mileage=mileage+driveKm;
       rented=false;
     }

     @Override
     public String toString() {
         return "Vehicle{" +
                 "brand='" + brand + '\'' +
                 ", speed=" + speed +
                 ", id='" + id + '\'' +
                 ", mileage=" + mileage +
                 ", rented=" + rented +
                 '}';
     }

     //met abstracta pt polimorfism
       public abstract void move();

     //met abstracta-fiecare copil decide regula
     public abstract boolean needsService();
     //met abstracta-ficare cls copil decide pretul
     public abstract double rentalPrice(int days);
 }

 class Car extends Vehicle {



     private int doors;

     public Car(String id,String brand, double speed,int mileage,boolean rented ,int doors) {
         super(id,brand, speed,mileage,rented);
         this.doors = doors;

     }

     public int getDoors() {
         return doors;
     }

     public void setDoors(int doors) {
         this.doors = doors;
     }

     @Override
     public String toString() {
         return "Car{" +
                 "doors=" + doors +
                 '}';
     }

     //sau
    /* @Override
     public String toString() {
         return "Car{" +
                 "brand='" + getBrand() + '\'' +
                 ", speed=" + getSpeed() +
                 ", doors=" + doors +
                 '}';*/
//sau
     /*
     @Override
    public String toString() {
        return "Car{" +
                "id='" + getId() + '\'' +
                ", brand='" + getBrand() + '\'' +
                ", speed=" + getSpeed() +
                ", mileage=" + getMileage() +
                ", rented=" + isRented() +
                ", doors=" + doors +
                '}';
      */


     @Override
     public void move() {
         System.out.println("Car moves on the road");
     }

     @Override
     public boolean needsService() {
         return getMileage()>=10000;
     }


     @Override
     public double rentalPrice(int days) {
         double price=50*days;
         if(doors>=4)
         {
             price=price+price*0.10;
         }
         return price;
     }

     @Override
     public boolean equals(Object o) {
         if (this == o) return true;
         if (!(o instanceof Car)) return false;
         Car car = (Car) o;
         return doors == car.doors;  //sau daca vr pt brand si speed care sunt private in Vehicle-> getBrand()

         /*  return Double.compare(getSpeed(), car.getSpeed()) == 0 &&
                doors == car.doors &&
                Objects.equals(getBrand(), car.getBrand()); */

         /* sau
         return doors == car.doors &&
                Double.compare(getSpeed(), car.getSpeed()) == 0 &&
                getMileage() == car.getMileage() &&
                isRented() == car.isRented() &&
                Objects.equals(getId(), car.getId()) &&
                Objects.equals(getBrand(), car.getBrand());
          */


     }




     @Override
     public int hashCode() {
         return Objects.hash(doors);
     }

     /* sau
     return Objects.hash(getId(), getBrand(), getSpeed(), getMileage(), isRented(), doors);
      */


 }

     class Motorcycle extends Vehicle
     {
         private boolean hasSidecar;
         public Motorcycle()
         {
             super();
         }

         public Motorcycle(String id,String brand,double speed,int mileage,boolean rented,boolean hasSidecar)
         {
             super(id,brand,speed,mileage,rented);
             this.hasSidecar=hasSidecar;
         }

         public boolean isHasSidecar() {
             return hasSidecar;
         }

         public void setHasSidecar(boolean hasSidecar) {
             this.hasSidecar = hasSidecar;
         }

         @Override
         public void move() {
             System.out.println("Motorcycle moves on the road");
         }

         @Override
         public boolean needsService() {
             return getMileage()>=6000;
         }

         @Override
         public double rentalPrice(int days) {
             double price=30*days;
             if(hasSidecar)
             {
                 price=price + 15*days;
             }

             return price;
         }

         @Override
         public String toString() {
             return "Motorcycle{" +
                     "hasSidecar=" + hasSidecar +
                     '}';
         }
     }



     class Truck extends Vehicle
     {

         private double loadCapacity;
         public Truck()
         {
             super();
         }

         public Truck(String id,String brand,double speed,int mileage,boolean rented,double loadCapacity)
         {
             super(id,brand,speed,mileage,rented);
             this.loadCapacity=loadCapacity;
         }


         public double getLoadCapacity() {
             return loadCapacity;
         }

         public void setLoadCapacity(double loadCapacity) {
             this.loadCapacity = loadCapacity;
         }

         @Override
         public void move() {
             System.out.println("Truck moves on the road");
         }

         @Override
         public boolean needsService() {
             return getMileage()>=15000;
         }

         @Override
         public double rentalPrice(int days) {
             return (80 + 0.02 * loadCapacity) * days;
         }

         @Override
         public String toString() {
             return "Truck{" +
                     "loadCapacity=" + loadCapacity +
                     '}';
         }
     }







