package org.example;
import java.sql.*;

//import org.h2.tools.Server;

public class Movie {
    private static final String URL = "jdbc:oracle:thin:@193.226.34.57:1521/orclpdb.docker.internal";
    private static final String USER = "NNNELEPCUN_51_SGBD";
    private static final String PASSWORD = "stud";

    public static void main(String[] args) {
        //try {   //optional
          //  Server webServer = Server.createWebServer("-webPort", "8083", "-tcpAllowOthers").start();
           // System.out.println("H2 Console started at:http://localhost:8083 ");


            //Connection=legatura intre Java si baza de date
            try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD)) {
                System.out.println("Connected to H2 database. ");

                //CREATE TABLE
                createTable(connection);

                //INSERT
                insertMovie(connection, "Inception", "Sci-Fi", 2010, 9.0);
                insertMovie(connection, "Titanic", "Drama", 1997, 8.5);
                insertMovie(connection, "Avatar", "Action", 2009, 8.0);

                //READ
                System.out.println("\n==MOVIES AFTER INSERT==");
                printAllMovies(connection);


                //UPDATE
                updateMovieRating(connection, 2, 9.2);

                System.out.println("\n==MOVIES AFTER UPDATE==");
                printAllMovies(connection);

                //DELETE
                deleteMovie(connection, 1);
                System.out.println("\n==MOVIES AFTER DELETE==");
                printAllMovies(connection);
            }

         catch (Exception e) {
            e.printStackTrace();
        }


    }

    private static void createTable(Connection connection) throws SQLException {
        String sql = """
                    CREATE TABLE movies(
                    id NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,                   
                    title VARCHAR2(100) NOT NULL,
                    genre VARCHAR2(100) NOT NULL,
                    release_year NUMBER NOT NULL,
                    rating NUMBER(3,1) NOT NULL
                )
                """;

        //Statement=folosit pt SQL simplu,fara ?
        try (Statement statement = connection.createStatement()) {
            statement.execute(sql);
            System.out.println("Table 'movies' created.");
        }
    }

    //insert=adauaga un film nou in baza de date
    private static void insertMovie(Connection connection,String title,String genre,int year,double rating) throws SQLException
    {
        String sql="INSERT INTO movies(title,genre,release_year,rating) VALUES(?,?,?,?)";

        //PreparedStatment=folosit cand avem valori variabile,adica ?
        try(PreparedStatement ps=connection.prepareStatement(sql))
        {
            ps.setString(1,title); //primul ?
            ps.setString(2,genre); //al doilea ?
            ps.setInt(3,year); //al treilea ?
            ps.setDouble(4,rating); //al patrulea ?

            ps.executeUpdate();  //pt insert
            System.out.println("Inserted movie: "+title);

        }
    }

    //read=afiseaza toate fimele

    private static void printAllMovies(Connection connection) throws SQLException
    {
        String sql="SELECT id,title,genre,release_year,rating FROM movies ORDER BY id";

        try(PreparedStatement ps=connection.prepareStatement(sql);
            ResultSet rs=ps.executeQuery())

        // ResultSet=rezultatul unui SELECT
        {
            while(rs.next())
            {
                System.out.println(
                        rs.getInt("id")+ "|"+
                                rs.getString("title")+ "|"+
                                rs.getString("genre")+ "|"+
                                rs.getInt("release_year")+ "|"+
                                rs.getDouble("rating")
                );
            }
        }

    }

    //UPDATE=modifica rating-ul unui film dupa id

    private static void updateMovieRating(Connection connection,int id,double newRating) throws SQLException
    {
        String sql="UPDATE movies SET rating= ? WHERE id= ?";

        try(PreparedStatement ps=connection.prepareStatement(sql))
        {
            ps.setDouble(1,newRating);
            ps.setInt(2,id);

            ps.executeUpdate();//pt update
            System.out.println("Updated movie id "+ id);
        }
    }

    //delete=sterge un film dupa id
    private static void deleteMovie(Connection connection,int id) throws SQLException
    {
        String sql="DELETE FROM movies where id=?";

        try(PreparedStatement ps=connection.prepareStatement(sql))
        {
            ps.setInt(1,id);

            ps.executeUpdate(); //pt delete
            System.out.println("Deleted movie id "+id);
        }
    }

}



//trb schimbat in pop.xml(sterg dependenta pt H2 si o adaug pe cea pt Oracle)
// trb schimbat la create tabel: AUTO_INCREMENT nu merge ca in H2->GENERATED ALWAYS AS IDENTITY acum,VARCHAR2 acum,INT/DOUBLE->NUMBER acum
//la atrbutele static final STRING URL,USER si PASSWORD cu user-ul si parola mea + URL de conectare: cel cu 193...,1521, orclpdb...
//se sterge import org.h2... si si partea cu Server webServer si System.out.println("H2 console started at:..." la oracle ramai doar cu conexiunea
//nu mai intru pe net pe link pt ca H2->avea browser console ,dar Oracle->NU are browser console=>vad tabelele in sql developer