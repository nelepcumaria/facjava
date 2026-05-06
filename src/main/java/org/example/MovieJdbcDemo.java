//task:
//Creați o soluție pentru a stoca informații despre filme într-o bază de date. BD-ul poate să fie un H2 in memory database,
// sau o instanță locală de Postgres sau chiar o baza de date relațională în cloud. Programul Java trebuie sa fie capabil
// sa ruleze operațiuni de tip CRUD (Create Read Update Delete) pe acea bază de date.
//Atenție la configurare. După cum puteți observa și în acest demo, folosim soluția Maven pentru management de dependințe.
// In pom.xml avem nevoie de dependința corectă pentru soluția de BD pe care o folosim. ( pt H2, avem dependința com.h2database)




package org.example;

import java.sql.*;

import org.h2.tools.Server;    //asta o pun daca vreau acea interfata vizuala(browser)

//am nevoie de CRUD

//create=insertMovie()
//read=printAllMovies()
//update=updateMovieRating
//delete=deleteMovie()

public class MovieJdbcDemo {
    //datele de conectare la baza H2
    //mem:moviesdb=baza este in memorie,deci exista doar cat ruleaza programul

    private static final String URL = "jdbc:h2:mem:moviesdb;DB_CLOSE_DELAY=-1";
    private static final String USER = "sa";
    private static final String PASSWORD = "";

    public static void main(String[] args)
    {
        try{   //optional
            Server webServer=Server.createWebServer("-webPort","8083","-tcpAllowOthers").start();
            System.out.println("H2 Console started at:http://localhost:8083 ");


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

        }catch(Exception e)
        {
            e.printStackTrace();
        }


    }


    //creeaza tabela movies
    private static void createTable(Connection connection) throws SQLException {
        String sql = """
                    CREATE TABLE movies(
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    title VARCHAR(100) NOT NULL,
                    genre VARCHAR(100) NOT NULL,
                    release_year INT NOT NULL,
                    rating DOUBLE NOT NULL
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
            System.out.println("Updated movie id"+ id);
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
            System.out.println("Deleted movie id"+id);
        }
    }


}

