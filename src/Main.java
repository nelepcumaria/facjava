import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.HashSet;
import java.util.Map;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.*;

public class Main {
    public static void main(String[] args)
    {
        //1.create an ArrayList<String> of student names; add at least 5 names; print all names; remove the 3rd name

        List<String> students=new ArrayList<>();
        students.add("medeea");
        students.add("mihaela");
        students.add("vladimir");
        students.add("ramona");
        students.add("rares");
        students.add("tudor");
        System.out.println(students);
        students.remove(2);
        System.out.println("lista dupa stergere:");
        System.out.println(students);

        //2.sum of Integers; create a List<Integer>; add 10 numbers; calculate the sum and average

        List<Integer> numbers=new ArrayList<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);
        numbers.add(60);
        numbers.add(70);
        numbers.add(80);
        numbers.add(90);
        numbers.add(100);

        Integer s=0;
        for(Integer i:numbers)
            s+=i;
        System.out.println(s);
        double average=(double)s/numbers.size();
        System.out.println(average);

        //3. reverse a list: given a list o integers , reverse the list manually
       //inversare lista: ex: [1, 2, 3, 4]  →  [4, 3, 2, 1]

        System.out.println("lista inainte:");
        System.out.println(numbers);
        List<Integer> reversed = new ArrayList<>();  //creez o lista goala
        for(int i = numbers.size() - 1; i >= 0; i--)

            //numbers.size() ex: [1,2,3,4,5]=>size=5
            //indexurile in java sunt: 0 1 2 3 4 deci ultimul index este 5-1=4
            //deci bucla incepe de la final: i = 4 → 3 → 2 → 1 → 0   -merge invers

            reversed.add(numbers.get(i));   //numbers.get(i) = ia elem de pe pozitia i

        //ex: numbers = [1, 2, 3, 4, 5]

        Iterațiile:
      /*  i	numbers.get(i)	reversed devine
        4   5	                 [5]
        3	4	                [5,4]
        2	3	               [5,4,3]
        1	2              	  [5,4,3,2]
        0	1	             [5,4,3,2,1]    */

        System.out.println("lista dupa");
        System.out.println(reversed);

      //=>nu se modif lista orginala,creez una noua si iau elem de la final la inceput
      //puteam si  Collections.reverse(numbers);  dar trb manual

        //4. unique words counter:
        //given a sentence , split it into words
        //store them in a Set<String>
        //print unique words and their count

    //am o propozitie, o sparg in cuv,scot duplicatele,afisez cuvintele unice+cate sunt

    String sentence="copiii merg merg in parc parc";
    String[] words=sentence.split(" ");  //split(" ") =sparge textul dupa spatiu => words=["copii","merg", "merg"..] adica tarnsf string in array
    Set<String> unique=new HashSet<>(); //Set: colectia care NU permite duplicatele,el va scoate merg si parc
    for(String word: words)  //ia fiecare cuvant din array si il baga in Set,aici se scapa de dubluri
        unique.add(word);
    System.out.println("unique words: ");
    for(String word:unique) //afiseaza fiecare cuvant unic,ordinea poate fi random
        System.out.println(word);
    System.out.println("count=  "+ unique.size());  //size() cate elem sunt in Set



         //5.word frequency counter:
        //input: "apple banana apple orange banana apple"
        //use a Map<String,Integer>
        //count how many times each word appears

      //Map: cheie-> valoare   adica    cuvant->de cate ori apare

        String text="apple banana apple orange banana apple";
        String[] w=text.split(" "); //sparge textul dupa spatiu,reezultatul devine un array
        Map<String,Integer> frequency =new HashMap<>(); //nu pastreaza ordinea
        for(String word : w) //pt fiecare cuv word din array-ul w  ->word va fi pe rand: apple,abnna,apple..
        {
            if(frequency.containsKey(word)) //verific daca exista deja acel cuv ca cheie in Map
                frequency.put(word,frequency.get(word)+1);  //daca exista deja,inseamna ca l-a mai intalnit si trb sa ii marim numarul
                   else frequency.put(word,1);              //frequency.get(word) ia valorea crt
        }                      //daca cuv nu exista inca: il adaug prima data cu val 1
        System.out.println(frequency);

  //ex: La început:  frequency = {}
        //word = "apple"  -apple nu există în map.
        //Intră pe else: frequency.put("apple", 1);
        //Map-ul devine: {apple=1}
        //word = "banana" -banana nu există.   frequency.put("banana", 1);
        //Map-ul devine: {apple=1, banana=1}
        //word = "apple" -apple există deja.
        //frequency.get("apple") este 1.
        //Deci: frequency.put("apple", 1 + 1);
        //Map-ul devine: {apple=2, banana=1}
        //word = "orange" -orange nu există.   frequency.put("orange", 1);
        //Map-ul devine: {apple=2, banana=1, orange=1}
        //word = "banana" -banana există deja.
        //Valoarea lui era 1. frequency.put("banana", 2);
        //Map-ul devine: {apple=2, banana=2, orange=1}
        //word = "apple" -apple există deja.
        //Valoarea lui era 2. frequency.put("apple", 3);
        //Map-ul final: {apple=3, banana=2, orange=1}


        //=> containsKey(word):  verif daca exista deja cuv in map
        //get (word) ia nr-ul crt al acelui cuv
        //put(word,valoare): adauga sau actualizeaza valoarea



        //6. Phone Book
        //Create a Map<String, String> (name → phone)
        //Add entries
        //Search by name
        //Print all entries

        Map<String,String> phone=new HashMap<>();  //cheia=numele(String) si valoarea=telefonul(String)
        phone.put("Jane","0722253558");
        phone.put("John","0247360114");
        phone.put("Joe","0722294523");

        String name="John";                     //.get()=METODA DE CAUTARE INTR-UN MAP,cauta dupa cheie nu dupa valoare
        System.out.println(phone.get(name));   //.get(key) =cauta cheia "John" si returneaza valoarea adica nr-ul de tlf

        for(Map.Entry<String,String> entry:phone.entrySet())   //entrySet() transf Map-ul intr-o colectie de perechi
        {                                                      //fiecare entry = o pereche(key+value)
            System.out.println(entry.getKey()); //returneaza numele
            System.out.println(entry.getValue()); //returneaza teelfonul
        }


        //7.students management system:
        //given the following class:
//        class Student {
//            String name;
//            int grade;
//        }
        //store students in a List<Student>
        //print all students
        //find the student with the highest grade

        List<Student> stud=new ArrayList<>();
        stud.add(new Student("izzy",8));
        stud.add(new Student("adela",5));
        stud.add(new Student("mirabela",7));
        stud.add(new Student("mihai",10));
        stud.add(new Student("ana",8));

        System.out.println(stud);

        int grade=0;
        Student bests=new Student();
        for(Student st: stud)
        {
            if(st.grade>grade)
            {
                grade=st.grade;
                bests=st;
            }
        }
        System.out.println(bests);


        //8.sort students by`;
        // name
        //grade

        //!!Comparable=sortare implicita(naturala),aleg in compareTo dupa ce crt vreau si Comparator=sortare custom
       //equals: compara obiecte   hashCode: necesar pt set/map

        Collections.sort(stud);  //foloseste compareTo(); sorteaza lista dupa nume
        System.out.println(stud);

        stud.sort(Comparator.comparing(stt->stt.grade)); //Comparator(lambda) -sorteaza dupa grade
        System.out.println(stud);                       //stt->stt.grade: pt fiecare student(stt) ia nota(grade adica stt.grade) si sorteaza dupa ea
                                         //stt e un nume de variabila si reprezinta un obiect Student din lista

   //in semianr:  d1.sort(Comparator.comparing(Dog::getName));  -apeleaza met getName() pt fiecare obiect Dog, echiv lamda:
      //  d1.sort(Comparator.comparing(dog -> dog.getName()));  aici accseaza o met,pe langa acolo un atribut ca aici grade e public,iar nume e privat-trb getter
//daca aveam getter la Student puteam scrie:stud.sort(Comparator.comparing(Student::getGrade));
//daca am met folosesc "::",daca nu,folosesc lambda



        //9.remove dupplicates from objects:
        //given a list of students(with duplicates), remove duplicates

         Set<Student> set=new HashSet<>(stud);  //new HashSet<>(stud) ia TOATE elem din lista si le baga intr un HashSet
                                                 //HashSet nu permite duplicate,deci le elimina automat
                                                //set-ul stie ca sunt duplicate pt ca am equals si hashCode
                                             //fara ele: HashSet NU ar sti ca sunt eagle si ar pastra duplicatele
        stud=new ArrayList<>(set);  //transformare inapoi in List, acum fac invers: Set->List pt ca Set nu are index,List are ,prob vrei din no List
        System.out.println(stud);

        //! concl: List->Set->List  List=lista cu dubluri  Set=filtru care scoate dublurile si List=versiune finala fara dubluri
        //!!!această linie este FOARTE folosită:   new HashSet<>(list) 👉 pentru eliminarea duplicatelor


       // 10. LRU Cache (Simplified)
        //Implement a basic cache using LinkedHashMap

        //LRU Cache-  LRU: Least Recently used(cel mai putin folosit recent)
        //am un cache(o lista limitata de elemente) -pastrez doar ultimele N elemenete folosite
        //daca adaug unul nou si e plin: sterg cel mai vechi/cel mai putin folosit

        //ex: am memorie de 3:  [A, B, C]  -folosesti A :  [B,C,A] (A devine "recent")
        //adaug D: [C,A,D] -B dispare(era cel mai vechi)

        LRUCache<String,Integer> cache=new LRUCache<>(3);  //creez cache cu capacitatea 3
        cache.put("A",1);
        cache.put("B",2);
        cache.put("C",3);   //am [A,B,C]

        cache.get("A");  //accesez A->devine "recent"=>[B,C,A]

        cache.put("D",4);  //acum depasesti limita,trb sa elimin cel mai vechi: B =>[C,A,D]

        System.out.println(cache);


        //11.Merge 2 Maps:   Map<String,Integer>
        //if key overlaps->sum values

        //am 2 map-uri,vr sa le combin intr-unul singur dar unele chei apar in ammbele map uri
        //in cazul asta daca cheia exista in ambele->aduna valorile

        //ex: Map1: A → 10  B  → 20  C → 30   si Map2: B->5  C->15  D->25
        //rezultat: A → 10  B → 25   (20 + 5)  C → 45   (30 + 15)  D → 25

        //creez cele 2 map-uri

        Map<String,Integer> map1=new HashMap<>();
        map1.put("A",10);
        map1.put("B",20);
        map1.put("C",30);

        Map<String,Integer> map2=new HashMap<>();
        map2.put("B",5);
        map2.put("C",15);
        map2.put("D",25);

        for(String key: map2.keySet()) //parcurg cheile din map2(keySet() imi da toate cheile din map2: [B,C,D]
        {
            if(map1.containsKey(key)) //verif daca exista acea chee deja in map1
                map1.put(key,map1.get(key)+map2.get(key));  //ex: key="B"  map1.get("B")=20 si map2.get("B")=5 =>map1.put("B",25)
            else map1.put(key,map2.get(key));   //ex: key="D" nu exista in map1 =>map1.put("D", 25);
        }

        System.out.println(map1);

        //keySet() -> da cheia
        //get(key) -> da valoarea(de la acea cheie)

        //containsKey() → verifică dacă există
        //put(key, valoare) → adaugă sau modifică
    }
}