//colectiile sunt structuri gata facute in java in care poti pastra mai multe valori/obiecte
//un array clasic: String[] arr = new String[10]; are dimens fixa
//o lista: List<String> list = new ArrayList<>();  creste automat cand adaugi elemnte


package collectionsIntro;

import java.util.Objects;

//este o clasa model.o folosim ca sa cream obiecte Dog si sa le punem in List/Set
public class Dog implements Comparable<Dog> //mostenesc clasa Comparable(inseamna ca obiectele Dog pot fi comparate intre ele) ,trb implemnetata metoda 'compareTo'
{                                //astfel pot fi sortate          compararea e folosita cand fac Collections.sort(d1)
    private String name;
    private int age;

    public Dog(){}  //imi permite: Dog d=new Dog();

    public Dog(String name, int age) //imi permite: Dog d=new Dog("Rex",5);
    {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }


  //equals() si hashCode() sunt importante pt HashSet-el le foloseste ca sa stie daca un obiect exista deja
//met spune cand 2 caini sunt considerati egali-daca au acelasi nume si varsta
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;  //trb sa fie neaparat din aceeasi clasa,nu accept mostenire
        //if (!(o instanceof Dog)) return false;  daca era asa accepta mostenire
        Dog dogs = (Dog) o;
        return age == dogs.age && Objects.equals(name, dogs.name); //este null-safe
        //return this.age == d.age && this.name.equals(d.name);  daca era asa si name==null, atunci arunca exceptie NullPointerException si programul crapa

    }

    //trb suprascris impreuna cu equals()
    //hashCode e folosit de HashSet/HashMap
    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }

    @Override
    public String toString() {
        return "Dogs{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }


    //imi spune cum se sorteaza cainii natural-la mine dupa varsta
    //ex: Dog("john 1", 10)  Dog("john 2", 7) Dog("john 3", 9)
// după Collections.sort(d1) devine: john 2 age 7, john 3 age 9,  john 1 age 10

    @Override
    public int compareTo(Dog other) {
        return Integer.compare(this.age,other.age);
    }
    //age este de tip 'int', iar in java, 'int' este primitiv, nu are metode
    //nu pot folosi compareTo() pt ca ea este metoda de obiect('int' nefiind obiect, fiind primitiv)
    //compare() = metoda care se cheama pe clasa(pe clasa Integer)
    //daca voiam sa compar dupa nume(string) ar fi mers cu compareTo(ca in c#) pt ca String este obiect

}
