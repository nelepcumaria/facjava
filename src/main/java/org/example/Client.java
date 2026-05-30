package org.example;
//client=initiaza conexiunea iar Server=asteapta conexiuna

import java.io.*;    //BufferReader,PrintWriter
import java.net.*;  //Socket
import java.util.Scanner; //citeste de la tastura

public class Client
{
    public static void main(String[] args)
    {
        try(
              Socket socket=new Socket("localhost",1234); //conecteaza te la serverul de pe caculatorul meu,pe portul 1234
              //localhost=calculatorul meu adica serverul ruleaza pe acelasi PC      1234=portul adica "usa" serverului
//la SERVER=eu ASTEPT coenxiuni(deci fara localhost)   la =eu ma CONECTEZ la serverClinet

              //INPUT STREAM: aici clientul primeste mesaje de la server
              BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream())

                );
                //OUTPUT STREAM=aici clientul trimite mesaje catre server
              PrintWriter out=new PrintWriter(socket.getOutputStream(),true);

              Scanner scan=new Scanner(System.in) //asta citeste ce scrii tu de la tastatura
           )
        {
            System.out.println("Denumire factura: "); //mesaj pt utilizator,apare in consola clientului: Denumire factura:

            String denumire=scan.nextLine(); //citeste ce scrii; ex: tu scrii: Apa calda si variabila denumire devine: Apa calda

            out.println(denumire); //clientul trimite Apa calda catre server

            String raspuns=in.readLine(); //primeste raspusnul: serverul trimite: Factura gasita: Apa calda iar clientul il primeste

            System.out.println(raspuns); //in consola clientului apare: Factura gasita: Apa calda

        }catch(Exception e)
        {
            e.printStackTrace();
        }

    }

}


   /* Fluxul complet
CLIENT
 scriu "Apa calda"
        ↓
 clientul trimite mesajul
SERVER
  primește mesajul
        ↓
  trimite răspuns
CLIENT
  primește răspunsul
        ↓
   îl afișează

    */


  /*  Diferența mare dintre client și server
SERVER: stă și așteaptă
CLIENT:  inițiază conexiunea

  Legătura dintre ele
  SERVER
  serverSocket.accept() = aștept client
  CLIENT
  new Socket(...) = mă conectez la server

        Ele “se întâlnesc” aici.*/

