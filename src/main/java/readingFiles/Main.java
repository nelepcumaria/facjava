package readingFiles;

import java.nio.file.Path;

import static readingFiles.FileDemo.*;


//programul lucreaza cu un fisier: students.txt care face 4 lucruri:
//scrie in fisier,citeste din fisier,adauga in fisier,verifica daca exista

//FileDemo este o clasa cu metode "helper"
//   demo=exemplu/demonstratie
//contine metode care arata cum lucrezi cu fisiere

public class Main   //aici se apeleaza metodele din FileDemo
{
    //Java Standard I/O
//    System.in   // input (keyboard)
//    System.out  // standard output (console)
//    System.err  // error output (console)
// Standard I/O is how your program communicates with the outside world — mainly through the console.
// Java File I/O

    public static void main(String[] args) {
        Path path = Path.of("students.txt");

       //Path=locatia fisierului

        //apeleaza metodele din FileDemo
        writeFile(path); //Writing to file...  creaza fisierul+scrie in el
        readFile(path);  //Reading file:  citeste si afiseaza
        appendToFile(path);
        readFile(path);
        checkIfExists(path);
    }

}
