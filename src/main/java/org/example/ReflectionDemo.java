package org.example;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;


class Person
{
    protected String country="Romania"; //(accesibil in acceasi clasa,in clasele copil(extends),in acelasi package)

    public Person(){};
    public Person(String country) {this.country=country;}
}



class Student extends Person implements Learnable
{
    private String name;
    private int age;

    public Student()
    {
        this.name="Unknown";
        this.age=0;

    }

    public Student(String name) {this.name=name;}


    /*public Student(String name,int age,String country)
    {
        super(country);   //neap aici prima linie altfel da err
        this.name=name;
        this.age=age;


    }*/

    public Student(String name,int age)
    {
        this.name=name;
        this.age=age;
    }


    public void sayHello(){System.out.println("Hello,my name is " + name + ".");}

    public void learn() {System.out.println("Students are learning.");}

    public void sayBye(String noise){};

    private void secretMethod(){System.out.println("Private method.");}

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}


public class ReflectionDemo {
    public static void main(String[] args) {
        try {
            //ex1)
            Class<?> studentClass = Student.class;

            System.out.println("Class name: ");
            System.out.println(studentClass.getName()); //=> Class name: org.example.Student
            System.out.println();


            System.out.println("Package name: ");
            System.out.println(studentClass.getPackage()); //=>package org.example daca adauagam si .getName() =>org.example
            System.out.println();

            System.out.println("Super class name: ");
            System.out.println(studentClass.getSuperclass().getName());  //=> org.example.Person  fara.getName() aparea si class inainte
            System.out.println();

            System.out.println("Implemented interfaces:");
            Class[] interfaces = studentClass.getInterfaces();  //imi da lista de interfete implemnetate de Student
            for (Class inter : interfaces) //in for,inter e deja interfata gasita,deci trb doar sa i afisez numele cu inter.getName()
            {
                System.out.println(inter.getName()); //=>org.example.Learnable
            }
            System.out.println();

//getSuperClass() retuneaza Class<?> adica "clasa parinte" iar getInterfaces() retuneaza Class<?>[] adica "lista de interfete implementate" pt ca interfetele tot tipuri/clase speciale sunt


            //ex2)
            System.out.println("Declared fields: ");
            Field[] fields = studentClass.getDeclaredFields();

            for (Field field : fields) {
                String modifier = Modifier.toString(field.getModifiers());
                System.out.println(modifier + " " + field.getType().getSimpleName() + " " + field.getName());  //adaug .getSimpleName()-ca sa nu imi mai apara si numele pachetului
            }                                    //=> private String name    private int age

            System.out.println();


            //ex3)
            System.out.println("Declared methods: ");
            Method[] methodes = studentClass.getDeclaredMethods();

            for (Method method : methodes) {
                String modifier = Modifier.toString(method.getModifiers());
                System.out.println(modifier + " " + method.getReturnType().getSimpleName() + " " + method.getName());
                //=>public void sayHello     public void learn

                //fiecare metoda are: method.getParameterType() care returneaza Class<?>[] adica lista parametrilor metodei
                Class[] params = method.getParameterTypes();  //imi da lista parametrilor clasei(ex: String.class,int.class)

                for (int i = 0; i < params.length; i++) {
                    System.out.println(params[i].getSimpleName()); //transforma: java.lang.String in String

                    //ca sa nu puna virgula dupa ultimul
                    if (i < params.length - 1) {
                        System.out.println(",");
                    }
                }

            }

            System.out.println();

            //ex4)
            Constructor constructor = studentClass.getConstructor();  //getConstructor(..) cauta constructorul iar newInstance(..) creeaza obiectul;  linia asta: cauta constructorul public Student()
            Object studentObject = constructor.newInstance();   //<=> Student s=new Student();  linia asta: creeaza obeictl folosind acel constructor
            //reflection lucreaza generic deci de aia Object studentObject si NU Student studentObject pt ca reflection nu stie neaparat ce clasa creeaza
            System.out.println("Created object: ");
            System.out.println(studentObject);
            System.out.println();


            //ex5)
            Method sayHelloMethod = studentClass.getMethod("sayHello");
            sayHelloMethod.invoke(studentObject);

            System.out.println();


            //ex6)
            Field nameField = studentClass.getDeclaredField("name");

            nameField.setAccessible(true);

            System.out.println("Original private name field: ");
            System.out.println(nameField.get(studentObject));

            nameField.set(studentObject, "Jim");

            System.out.println("Modified object: ");
            System.out.println(studentObject);
            System.out.println();


            //ex7)
            Method secretMethod = studentClass.getDeclaredMethod("secretMethod");

            secretMethod.setAccessible(true);

            System.out.println("Calling private method: ");
            secretMethod.invoke(studentObject);
            System.out.println();

            //ex 8)
            Constructor constructor1 = studentClass.getConstructor();
            Object studentObject1 = constructor1.newInstance();

            System.out.println("Created object:");
            System.out.println(studentObject1);
            System.out.println();

            Constructor constructor2 = studentClass.getConstructor(String.class, int.class);
            Object studentObject2 = constructor2.newInstance("Sara", 20);

            System.out.println("Created object:");
            System.out.println(studentObject2);
            System.out.println();

            Constructor constructor3 = studentClass.getConstructor(String.class);
            Object studentObject3 = constructor3.newInstance("Paul");

            System.out.println("Created object:");
            System.out.println(studentObject3);
            System.out.println();


            //ex9)
            System.out.println("Object inspector:");
            Student student = new Student("Ana", 20);
            inspect(student);

            System.out.println();

            //ex10
            Student s = new Student("Ana",20);

            String json = toJson(s);

            System.out.println(json);
            System.out.println();

            //ex11)
            System.out.println("CSV mapper:");

            String[] columns = {"name", "age"};  //asta spune ce campuri avem in CSV adica prima valoare merge in name si a doua merge in age
            String row = "Ana,20";  //asta e randul citit

            Object obj = fromCsv(columns, row);

            System.out.println(obj);
            System.out.println();


        } catch (Exception e) {
            e.printStackTrace();
        }


    }

    //ex9)pun aici metoda pt ca in Java NU poti avea met "libere" direct in fisier, ci totul trb sa fie intr o clasa(adica variabilele si metodele)
    //nu am pus o in cls Student pt ca met insepct(Object obj) NU descrie un student ci ea inspecteaza ORICE obiect; este unealta de reflection
    //si e in afara main ului pt ca main este o metoda si nu poti defini metode in inetriorul altei metode in Java
    public static void inspect(Object obj) {
        try {
            Class cls = obj.getClass(); //obj.getClass() e nou adica afla clasa obiectului primit
            Field[] fields = cls.getDeclaredFields();  //ex2

            for (Field field : fields) //ex2
            {
                field.setAccessible(true); //ex6

                System.out.println(field.getName() + "=" + field.get(obj));
            }                                                  //ex6

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public static String toJson(Object obj) {
        try {
            Class cls = obj.getClass(); //afla clasa obiectului primit; daca trimiti Student s=new Student(..) atunci cls devine Student.class
            Field[] fields = cls.getDeclaredFields(); //ia toate atributele name si age

            String json = "{";

            for (int i = 0; i < fields.length; i++) {
                fields[i].setAccessible(true); //pt ca name si age sunt private; fara asta Java nu te lasa sa le citesti

                json = json + "\"" + fields[i].getName() + "\":\"" + fields[i].get(obj) + "\"";
                                      //imi da name,age                //imi da valoarea din obiect: Ana, 20

                //daca nu e ultimul field,pune virgula
                if (i < fields.length - 1) {
                    json = json + ",";  //lipesc textul
                }

            }

            json = json + "}";
            return json;

        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }


    public static Object fromCsv(String[] columns, String row)
    {
        try
        {
            Student student = new Student();  //creaza un obiect gol: Student{name='Unknown', age=0}

            Class cls = student.getClass();

            String[] values = row.split(",");  //il sparge dupa virgula -> rezultatul: values[0]=Ana si values[1]=20

            for(int i = 0; i < columns.length; i++)
            {
                Field field = cls.getDeclaredField(columns[i]); //cauta campul dupa nume.cand i=0: columns[0]="name" deci cauta campul: private String name;
                field.setAccessible(true);                        //cand i=1: columns[1]="age" cauta campul: private int age;
                //imi da voie sa modific campul privat

                //asta e partea mai importanta pt ca din CSV toate valorile vin ca text. Dar age este int,deci trb transformat: Integer.parseInt("20") devine: 20 adica numar
                if(field.getType() == int.class)                                  //pt name,nu trb transformat,pt ca e deja text
                {
                    field.set(student, Integer.parseInt(values[i]));
                }
                else
                {
                    field.set(student, values[i]);
                }
            }

            return student;

        }catch(Exception e)
        {
            e.printStackTrace();
            return null;
        }
    }
    //pe scurt ex 11 face asta: columns: name, age     row: Ana,20
    //name = Ana   age = 20  si creeaza obiectul Student


}

//1.Print class information
//Given a class Student, print its class name, package name, superclass, and implemented interfaces.

//daca nu am superclass explicit->vede doar Object si daca nu am interfaces->array gol
//(Student mosteneste implicit Object pt ca toate clasele mostenesc Object in Java deci studentClass.getSuperclass() mi ar afisa: class java.lang.Object,
// dar pt interfaces studentClass.getInterfaces() ar intoarce un array gol pt ca Student nu implementeaza nicio interfata )
//getSuperClass() returneaza: O SINGURA clasa pt ca in Java poti mosteni o singura clasa
//getInterfaces() retuneaza ARRAY pt ca poti implementa mai multe interfete  ex:implements Learnable, Serializable, Cloneable

//2.List all fields
//Print all declared fields of a class, including their names, types, and modifiers(private,public,protected,static,final etc)
//dar java nu da direct textul: private ci un cod numeric intern,de aia trebuie Modifier.toString()

//3.List all methods
//Print all declared methods of a class, including return type, parameters, and modifiers

//4.Create an object dynamically
//Use reflection to create an instance of a class with a no-argument constructor.

//5.Call a public method
//Invoke a public method like sayHello() using reflection.

//6. Access a private field
//Read and modify a private field such as private String name.

//7. Invoke a private method
//Call a private method using setAccessible(true).

//8.Constructor selection
//Create objects using different constructors, such as:
//Student(), Student(String name), Student(String name, int age)

//9. Build a simple object inspector
//void inspect(Object obj). -It should print all fields and their current values.

//Primești un obiect: Student s = new Student("Ana",20);  și metoda trebuie să afle automat:
//name = Ana, age = 20   FĂRĂ să scrii direct:  s.name, s.age   ci prin reflection.

//De unde știi deja asta?
//Din Ex. 2 știai deja: getDeclaredFields() adică: ia toate câmpurile clasei.
//Din Ex. 6 stiai deja: field.get(obj)  adică:  ia valoarea câmpului din obiect.

//Ex. 9 = combinația lor  adica: iei toate câmpurile; pentru fiecare:
//afișezi numele; afișezi valoarea lui.

//Ce e nou? Doar faptul că: metoda primește Object obj;  și trebuie să afle singură ce clasă are.
  //Asta: Class<?> cls = obj.getClass(); înseamnă: Ia clasa obiectului primit.
  //Exemplu  Student s = new Student("Ana",20);    atunci: obj.getClass()    devine: Student.class


//!dif intre ex 2 si 6; la 2 doar ma uit la fisa tehnica a clasi iar la 6 vreau sa intru efectiv in campul private si sa ii citesc/modific valoarea

//10. JSON serializer
//Convert an object into JSON by reading its fields with reflection.
// Example output:  {"name":"Ana","age":20}


//11. CSV mapper
//Read a CSV row and create an object by matching column names to fields.
//adica ai un rand CSV: Ana,20 si vrei sa creezi automat: Student{name='Ana', age=20}
//ideea: pp ca ordinea coloanelor este: name,age si valorile sunt Ana,20
//deci: String[] columns = {"name", "age"};   String row = "Ana,20";
//Apoi: spargem rândul după virgulă;  creăm obiect Student; punem valorile în câmpuri cu reflection.