package org.example;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

// Demo annotation that can be read at runtime

//@Info nu e o clasa normala,de aia apare cu verde,ca un fel de simbol special
//este o ADNOTARE CUSTOM
//adnotarile sunt lucruri de forma: @Override,@Deprecated,@Test
@Retention(RetentionPolicy.RUNTIME) //aceasta adnotare sa existe si in timpul rularii programului,ca sa
                                     // pot sa o citesc cu reflection; fara RUNTIME,refelction nu ar putea sa o vada
@interface Info {
    String author();
    String version();
}
//in cazul meu proful a creat una noua,adica pune niste informatii suplimentare pe clasa Person
@Info(author = "Demo Author", version = "1.0")
//@Data: getteri si setteri nu o sa ma fie la vedere

//clasa normala
class Person
{

    private String name;
    private int age;

    public Person() {   //daca fac new Person(); obiecttul va avea name=Unknown si age=0
        this.name = "Unknown";
        this.age = 0;
    }

    public Person(String name, int age) {  //daca fac new Person("Alice",30); obiectul va avea val astea
        this.name = name;
        this.age = age;
    }

    public void sayHello() {
        System.out.println("Hello, my name is " + name + ".");
    }
    //met publica fara parametri
    public String greet(String otherPerson) {
        return "Hello " + otherPerson + ", I am " + name + ".";
    }
    //metoda publica cu parametru si return

    private void secretMethod() {
        System.out.println("This is a private method.");
    }
    //metoda privata care normal,din afara clasei nu ai voie sa o chemi direct(person.secretMethod(); ->nu merge)
    //dar cu refelection,o poti accesa daca folosesti: setAccesible(true)

    @Override
    public String toString() {
        return "Person{name='" + name + "', age=" + age + "}";
    }
}


public class ReflectionDemo
{ //incercam sa aflam detalii in timpul runtimeului

    public static void main(String[] args) {
        try {
            // Demo 1: Get Class information at runtime
            Class<?> personClass = Person.class; //incercam sa ne dam seama ce fel de cls e acest Person

//!!NU CREEZI un obiect Person; nu e acelasi lucru cu: Person p=new Person();
//linia asta ia "fisa tehnica" a clasei Person
//Person p = new Person();  ->creez un om concret
//Class<?> personClass = Person.class;  ->iau dosarul clasei Person și văd ce are în interior.
//cu personClass poti intreba: personClass.getName(); personClass.getDeclaredFields(); personClass.getDeclaredMethods(); personClass.getDeclaredConstructors();

            //deci demo 1 afla numele clasei; linia cu personClass.getName(); afiseaza numele complet al clasei; de ce complet? pt ca include si pachetul: package org.example;
            System.out.println("Class name:");
            System.out.println(personClass.getName()); //cu debugg ne afiseaza- Class name:org.example.Person(org de la numele pachetului)
            System.out.println();

            // Demo 2: Read annotation data
            //deci demo 2 citeste adnotarea @Info; aici clasa Java intreaba daca clasa Person are adnotarea @Info
            //daca da,o citeste pt ca sus am: @Info(author=...,version=...)  asta e util cand vrei sa pui infomatii speciale pe clase
            if (personClass.isAnnotationPresent(Info.class)) {  //interogare despre cls Persoana,vrem sa stim daca e vreo adnotare-e practic o metadata speciala fie ne arata inf speciale despre cls sau ii ordona cls sa faca ceva operatiuni speciale
                Info info = personClass.getAnnotation(Info.class);

                System.out.println("Annotation data:");
                System.out.println("Author: " + info.author());
                System.out.println("Version: " + info.version());
                System.out.println();
            }

            // Demo 3: List declared fields
            //deci demo 3 listeaza atributele clasei    Field=un atribut al clasei
            //getDeclaredFields() ia campurile declarate in cls Person(name si age) si le pune intr-un array
            System.out.println("Declared fields:");
            Field[] fields = personClass.getDeclaredFields(); //cls speciala Field va fi array

            //pt ficare atribut afiseaza: String name  int age
            //field.getType()= tipul atributului    field.getType().getSimpleName()=tipul simplu,fara pachet   field.getName()=numele atributului
            for (Field field : fields) { //for modernizat
                System.out.println(field.getType().getSimpleName() + " " + field.getName());
            }

            System.out.println();

            // Demo 4: List constructors
            //demo 4 listeaza constructorii     Constructor=constructorul clasei    in Person am 2 constructori de aceea ii afiseaza pe amandoi
            System.out.println("Constructors:");
            Constructor<?>[] constructors = personClass.getDeclaredConstructors(); //Constructor e la fel o cls speciala
                                                              //<?> placeholder, inseamna "nu stiu exact ce tip este aici si nu ma intereseaza acum"( la inceput il poti gandi " ca orice tip")

            for (Constructor<?> constructor : constructors) {
                System.out.println(constructor); //ne afis 2 constructori unul cu param,unul fara
            }

            System.out.println();

            // Demo 5: List declared methods
            //demo 5 listeaza metodele   Method=o metoda a clasei    in Person am 4 metode
            System.out.println("Declared methods:");
            Method[] methods = personClass.getDeclaredMethods();   //Method alta clasa tot un array

            //afiseaza tipul returnat si numele metodei
            for (Method method : methods) {  //parcurgem lista de metode
                System.out.println(method.getReturnType().getSimpleName() + " " + method.getName());
            }

            System.out.println();

            // Demo 6: Create an object dynamically using a constructor
            //demo 6 creeaza obiect dinamic cu constructorul
            Constructor<?> constructor = personClass.getConstructor(String.class, int.class);  //preluam din PersonClass constr care ne trebuie
            Object personObject = constructor.newInstance("Alice", 30);  //daca folosesc newInstance:neaparat cu param         //nu mai e array e un sg constructor

             //cele 2 linii de mai sus sunt echiv cu: Person personObject=new Person("Alice",30)  doar ca aici nu scrii direct new Person(..),ci cauti constructorul prin reflection
             //Linia: personClass.getConstructor(String.class, int.class); înseamnă: „Dă-mi constructorul public care primește un String și un int.”
            //Adică acesta: public Person(String name, int age)
            //Apoi: constructor.newInstance("Alice", 30); creează obiectul.
            //de ce il pune in object? pt ca reflection lucreaza generic; java stie ca a creat un obiect,dar il trateaza ca Object

            System.out.println("Created object:");
            System.out.println(personObject);
            System.out.println();

            // Demo 7: Call a public method dynamically        apelez o met din interiorul clasei;trag  din interiorul cls parinte(Person) toate comportamnetele pe care le are disponilie(la mine  4 metode)
            //demo 7 apeleaza met publica fara parametrii
            //aici caut met: sayHello() apoi o chemi pe obiectul creat anterior
            Method sayHelloMethod = personClass.getMethod("sayHello");  //nu poti folosi o met a clasei daca nu am instantiat obiectul-numai la met statice merge
            sayHelloMethod.invoke(personObject);  //<=>personObject.sayHello(); dar prin reflection trb scris asa; invoke inseamna :apeleaza met"

            System.out.println();

            // Demo 8: Call a public method with an argument and return value
            //demo 8 apeleaza metoda publica cu parametru    aici cauti metoda: greet(String otherPerson) de asta scriu "greet",String.class adica metoda se numeste greet si primeste un String
            Method greetMethod = personClass.getMethod("greet", String.class);
            Object greeting = greetMethod.invoke(personObject, "Bob");  //"...args"  este o met lazy prin care se spune ca s ar putea sa am mai mult de 1 param(pana la infinit)
                              //apeleaza met greet pe obiectul personObject si trimite parametrul "Bob"  =>Hello Bob, I am Alice.

            System.out.println("Result from greet method:");
            System.out.println(greeting);
            System.out.println();

            // Demo 9: Access and modify a private field
            //demo 9 acceseaza si modifica atributul privat     aici caut atributul privat: private String name;
            Field nameField = personClass.getDeclaredField("name");      //daca ai incerca sa il citesti direct,nu ai voie,pt ca e private

            // Allows access to a private field
            nameField.setAccessible(true);   //de aia fac asa: inseamna -"permite mi sa accesez acest camp privat"

            System.out.println("Original private name field:");
            System.out.println(nameField.get(personObject));  //citeste valoarea lui name din obiectul personObject,initial e Alice

            nameField.set(personObject, "Charlie"); //modif numele din Alice in Charlie

            System.out.println("Modified object:");
            System.out.println(personObject);  //=>Person{name='Charlie', age=30}
            System.out.println();

            // Demo 10: Call a private method
            //demo 10 cauta metoda privata: private void secretMtehod(),fiind privata nu ai acces normal la ea
            Method secretMethod = personClass.getDeclaredMethod("secretMethod");

            // Allows access to a private method
            secretMethod.setAccessible(true);  //de aia fac asa

            System.out.println("Calling private method:");
            secretMethod.invoke(personObject); //=>This is a private method.




        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


//Diferență importantă: getMethod vs getDeclaredMethod
//Ai două variante: getMethod()  și  getDeclaredMethod()
//getMethod() caută doar metode publice. Exemplu: personClass.getMethod("sayHello");  merge, pentru că sayHello este publică.
//Dar:  personClass.getMethod("secretMethod");  nu merge, pentru că secretMethod este privată.
//pntru metode private folosești: getDeclaredMethod("secretMethod");
//La fel pentru câmpuri: getDeclaredField("name")  merge și pentru private.

//getDeclaredFields()  toate câmpurile declarate în clasa curentă(inclusiv private)
//getFields()=doar câmpurile PUBLIC (inclusiv moștenite)


//Diferență importantă: getConstructor vs getDeclaredConstructor
//getConstructor() caută constructor public.
//getDeclaredConstructor() caută constructor declarat în clasă, chiar dacă e private.
//in seminarul tău constructorii sunt publici, deci merge:  personClass.getConstructor(String.class, int.class);