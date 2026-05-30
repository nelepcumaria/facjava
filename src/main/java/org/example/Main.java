package org.example;

import java.io.BufferedReader;
import java.sql.*;
import java.util.ArrayList;
import java.io.*;
import java.util.*;
import org.json.JSONArray; //ex5
import org.json.JSONObject;//ex5
import org.json.JSONTokener;

public class Main {
    public static void main(String[] args) {
        try (Connection connection = DriverManager.getConnection("jdbc:sqlite:intretinere.bd")) {

            //EX1)  si EX2)
            ArrayList<Factura> lista = new ArrayList<>(); //am creat colectia

            BufferedReader br = new BufferedReader(new FileReader("date/intretinere_facturi.txt")); //am deschis fisierul

            //trb sa citesc linie cu linie
            String linie;
           /* while((linie=br.readLine())!=null)
            {
                System.out.println(linie); //imi citeste normal fisierul
            }*/


            //acum obiectele Factura trb salvate intr o colectie
            while((linie=br.readLine())!=null)
            {
                String[] valori=linie.split(",");

                String denumire=valori[0];  //am convertit tipurilesta
                String repartizare=valori[1];
                double valoare=Double.parseDouble(valori[2]);

                Factura f=new Factura(denumire,repartizare,valoare); //am creat obiectul

                lista.add(f); //l-am adaugat in lista

            }
            for(Factura f: lista)
            {
                System.out.println(f);
            }
            System.out.println();


            //3.Scrieți în fișierul: intretinere_noua.txt  facturile cu valoare mai mică de 500.
            //(De aia în fișier nu apare „Apa caldă” — are 800)
            PrintWriter out=new PrintWriter(new File("date/intretinere_noua.txt"));

            for(Factura f : lista)
            {
                if(f.getValoare()<500)
                {
                    out.println(f);  //am pus f in loc de f.getValoare() ca vr sa scriu obiectul Factura,nu doar valoarea
                }

            }
            out.close();
            System.out.println();


            //4.Afișați numărul facturilor pentru fiecare tip de repartizare:
            //persoane,suprafață, apartament

            HashMap<String,Integer> hm=new HashMap<>();

            for(Factura f : lista) //parcurgere lista
            {
                String repartizare=f.getRepartizare();

                if(hm.containsKey(repartizare))
                {
                    hm.put(repartizare,hm.get(repartizare)+1); //incrementare
                }
                else {
                    hm.put(repartizare,1); //adaugare cheie noua
                }
            }
            System.out.println(hm);
            System.out.println();


            //EX7)
            createTableFacturi(connection);
            for(Factura f : lista)
            {
                insertFacturi(connection,f);
            }
            printAllFacturi(connection);
            System.out.println();


            //EX9) Afișați valoarea totală pentru fiecare tip de repartizare.
            //Ex: persoane -> 810, suprafata -> 300, apartament -> 100
            System.out.println("Valoare totala: ");

            HashMap<String,Double> totaluri=new HashMap<>();  //!!neaparat inainte de for ca altfel se goleste de fiecare data

            for(Factura f: lista) {
               // System.out.println(f.getDenumire());

                String repartizare = f.getRepartizare();
                double valoare = f.getValoare();

                if (totaluri.containsKey(repartizare)) {
                    totaluri.put(repartizare, totaluri.get(repartizare) + valoare);
                } else {
                    totaluri.put(repartizare, valoare);
                }
            }

                System.out.println(totaluri); //neaparat in afara
            System.out.println();


            //EX5)scrie facturile intr un fisier JSON

            JSONArray jsonArray=new JSONArray(); //creaza lista JSON, adica []
            for(Factura f: lista)
            {
                JSONObject obj=new JSONObject(); //creeaza un obiect JSON adica {}

                obj.put("denumire",f.getDenumire()); //pune in JSON denumirea facturii
                obj.put("repartizare",f.getRepartizare());
                obj.put("valoare",f.getValoare());

                jsonArray.put(obj); //baga obiectul in lista JSON
            }

            PrintWriter jsonOut=new PrintWriter(new File("date/intretineri.json"));
            jsonOut.println(jsonArray.toString(4)); //scrie Json-ul in fisiser,cu identare frumoasa adica cu 4 spatii
            jsonOut.close();


            System.out.println("Fisierul JSON a fost creat.");
            System.out.println();


            //EX6) citiri facturile din JSON      la TXT citeam text simplu,la Json lucrez cu obiecte speciale: JSONArray si JSONObject
            // am creat JSON-ul si acum trebuie doar sa il citesti inapoi
            //Adică: intretineri.json->JSONArray->JSONObject->Factura
//trb sa citesc fiecare obiect,sa creez obiecte Factura si sa le afisez

            //JSONArray array=new JSONArray(..): citeste lista JSON:  [{..},{..}]    new JSONTokener: ajuta Java sa inteleaga fisierul JSON
            //new FileReader(...) deschide fisierul
            JSONArray array=new JSONArray(new JSONTokener(new FileReader("date/intretineri.json")));

            for(int i=0;i<array.length();i++) //parcurge toate obiectele JSON
            {
                JSONObject obj=array.getJSONObject(i);  //ia: {"denumire":"Gaze naturale"}

                String denumire=obj.getString("denumire");  //obj.getString("denumire") ia valaorea adica Gaze naturale
                String repartizare=obj.getString("repartizare");
                double valoare=obj.getDouble("valoare");

                Factura f=new Factura(denumire,repartizare,valoare); //creez obiectul Factura ca la TXT

                System.out.println(f);
            }

            System.out.println();

        }catch(Exception e)
        {
            e.printStackTrace();;
        }
    }


    private static void createTableFacturi(Connection connection) throws  SQLException{
        String sql= """
                CREATE TABLE IF NOT EXISTS facturi(
                denumire TEXT PRIMARY KEY,
                repartizare  TEXT NOT NULL,
                valoare DOUBLE NOT NULL
                )
                             
                """;
        try(Statement statment=connection.createStatement())
        {
            statment.execute(sql);
            System.out.println("Table facturi created: ");
        }
    }

   private static void insertFacturi(Connection connection,Factura f)  throws SQLException{
        String sql="INSERT OR REPLACE INTO facturi(denumire,repartizare,valoare) VALUES(?,?,?)";

        try(PreparedStatement ps=connection.prepareStatement(sql))
        {
            ps.setString(1,f.getDenumire());
            ps.setString(2,f.getRepartizare());
            ps.setDouble(3,f.getValoare());

            ps.executeUpdate();
        }
   }

   private static void printAllFacturi(Connection connection) throws SQLException
   {
       String sql="SELECT denumire,repartizare,valoare FROM facturi";
       try(PreparedStatement ps=connection.prepareStatement(sql);
                    ResultSet rs=ps.executeQuery())
       {
           while(rs.next())
           {
               System.out.println(rs.getString("denumire") + "|" +
                       rs.getString("repartizare") + "|" +
                       rs.getDouble("valoare")
               );
           }
       }
   }

}



   /* Schema universală JDBC

        Tu deja o stăpânești:

        CREATE TABLE
        Statement
        execute()
        INSERT
        PreparedStatement
        set...
        executeUpdate()
        SELECT
        ResultSet
        while(rs.next())*/