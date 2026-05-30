package org.example;
//clasa asta e serverul,adica programul care sta si asteapta ca un client sa se conecteze la el

import java.io.*; //BufferedReader,InputStreamReader,PrintWriter
import java.net.*; //pt Socket,ServerSocket

public class SimpleServer
{
    public static void main(String[] args)
    {
        try(
                ServerSocket serverSocket=new ServerSocket(1234) //asta porneste serverul pe portul 1234
                )                                   //gandeste portul ca o "usa" : Serverul sta la usa 1234 si asteapta clientul
        {
          System.out.println("Server started...");

          Socket socket=serverSocket.accept(); //asteapta pana se conecteaza un client
                                               //f important!! programul se blocheaza aici pana pornesti clientul

            //INPUT: primeste mesaj de la client: pregatesc serverul sa CITEASCA ce trimite clientul
          BufferedReader in=new BufferedReader(new InputStreamReader(socket.getInputStream()));

          //socket.getInputStream()=canalul prin care serverul primeste date
            //InputStreamReader=transforma bytes in text
            //BufferReader=iti permite sa citesti usor o linie cu readLine()

            //OUTPUT: trimite mesaj catre client: pregatesc serverul sa TRIMITA mesaj catre client
          PrintWriter out=new PrintWriter(socket.getOutputStream(),true);
                //socket.getOutputStream()=canalul prin care serverul trimite date
            //PrintWriter=iti permite sa trimiti text cu println()
            //true înseamnă auto-flush: trimite mesajul imediat, nu îl ține blocat în memorie.


            //CITESTE MESAJUL CLIENTULUI
          String mesaj=in.readLine();//aici serverul   primeste ce a scris clientul; ex: Apa calda si serverul pune in variabila mesaj: Apa calda
            //AFISEAZA PE CONSOLA SERVERULUI
          System.out.println("Clientul a trimis: " + mesaj); //asta apare pe conosla serverului,nu in consola clientului
            //TRIMITE RASPUNS CLIENTULUI
          out.println("Factura gasita: " + mesaj); //asta trimite inapoi clientului: Factura gasita: Apa calda

       }catch(Exception e)
        {
            e.printStackTrace();
        }
    }

}
//cu try pt ca la retea pot aparea err: port ocupat,clientul nu se conecteaza,conexiune interupta

    /*Fluxul complet
    Rulezi serverul.
    Serverul afișează:  Server started...
    Serverul așteaptă la:  serverSocket.accept()
    Rulezi clientul.
    Clientul trimite o denumire.
    Serverul primește denumirea.
    Serverul trimite răspuns.
    Clientul afișează răspunsul.*/


/*    Pe scurt
ServerSocket = serverul care ascultă.
accept()= așteaptă client.
Socket= conexiunea cu clientul.
BufferedReader= primește text.
PrintWriter= trimite text.*/