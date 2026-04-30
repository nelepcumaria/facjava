package genericsIntro;

import java.util.ArrayList;
import java.util.List;

public class Main {
//    Generics let you write classes and methods that work with different types while keeping type safety.
//    Without generics, you often store values as Object, and then you have to cast them back later. That is error-prone.
//    With generics you can say:
//    Box<String>
//    Box<Integer>
//    So the compiler knows what type is supposed to be inside.

//    advantages:
//    Type safety at compile time
//    Less casting
//    Reusable code
//    Clearer APIs



    public static void main(String[] args) {
        List<String> names = new ArrayList<>();  //lista care accepta doar String-uri
        names.add("Ana");           //de asta merge asta,dar nu merge names.add(10) pt ca 10  e Integer,nu String
        names.add("Mihai");

        // names.add(10);   // compile-time error
        String first = names.get(0);   // no cast needed
    }

}


//generics-inseamna ca poti face clase/metode care lucreaza cu tipuri diferite
//asta e ideea principala la Generics: Java stie dinainte ce tipuri ai voie sa pui intr o colectie
//fara generics,era mai periculos,inaintea puteai avea ceva de genu:
//  List list = new ArrayList();
//  list.add("Ana");
//  list.add(10);
//aici lista accepta orice:problema apare cand scoti valori:
//  String name = (String) list.get(1);
//dar list.get(1) este 10,deci apare err
//cu genrics,Java te opreste din start

