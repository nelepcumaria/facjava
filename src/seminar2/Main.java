package seminar2;

public class Main {
//public inseamna ca met poate fi accesata de oriunde
//static inseamna ca metoda apartine clasei,nu obiectului
//adica java poate sa ruleze fara sa creeze mai intai un obiect
//void inseamna ca met nu returneaza nimic
//main este numele special pe care java il cauta ca sa inceapa programul
//(String[] args): asta este lista de parametri.In java met pot primi informatii din exterior
 //string=text; []=vector(lista); args= numele variabilei;
 //=>o listă de texte primite când pornește programul
//ex:java Main salut lume
////atunci:args[0] = "salut" si args[1] = "lume"
//și dacă scrii:System.out.println(args[0]); va afișa: salut

    public static void main(String[] args)  //metoda de start a programului java
    {    //obiect creat cu constructoul gol
        Books c1=new Books(); //obiect creat in memoria programului
        //referinta mea e doar o referinta temporara
        //dupa ce dereferentiez un obiect,nu il mai pot modif
        //daca gaseste un obiect diferentiat,il sterge din memorie
        //obiectul de tip Books e salvat in heap,c1 este referinta catre el,salvata pe stack

         //obiect creat cu constructorul cu 3 parametri
        Books c2=new Books("Ion","Liviu Rebreanu",350);


        //ca sa vad ce ruleaza,afisez ceva(chat)
        System.out.println("programul merge!");

      //  System.out.println(c2.titlu);  cand le fac private schimb linia aceasta

        System.out.println(c2.getTitlu());
        c2.setTitlu("Morometii");
        System.out.println(c2.getTitlu());

    }

}


//1.
//creati o cls Book
//adaugati 3 atribute
//creati constructori
//creati 2 obiecte,unul gol si unul cu 3 parametri
//2.
//aplicati principiul de incapsulare pt clasa noastra(se fac atributele private)
// si apoi sa fac pt ele getter si setter


//mostenire:
//cls parinte:atribute si metode
//cls derivata:va mosteni atr+met de mai sus,putem adauga si altele
//prin cuvantul:extends
//putem sa suprascriem(supradefinim) metode din cls parinte(@Override)
//nu se accepta mostenire multipla,adica o cls de parinte in plus(o clasa sa mosteneasca 2 sau mai multe clase)
//putem avea implementare de mai multe interfete prin cuvantul implements Ibehaviour
// (daca implementezi intefata trb implemnetata si metoda)
//cls abstracta nu poate fi instantiata(NU pot face obiect)


//supradefinire vs supraincarcare
//am o metoda(cu un corp)
//supradefinire: signatura la fel,schimb corpul
//supraincarcare:acelasi nume,dar parametrii diferiti

//orice cls in java mosteneste clasa Object(by default)

//super: face referinta catre constructorul cls parinte
//e folosit si pt metode(folosec cuvantul 'super' pt a apalea si metoda din cls parinte)

//pachete-pt a organiza informatia;ele vor fi definite la inceputul cls
//final pe o clasa-nu poate sa mai fie modificat(atr)/suprascrisa(met)/nu pot fi definite clase derivate din ea(clase)->acelasi lucru cu CONST de la poo



