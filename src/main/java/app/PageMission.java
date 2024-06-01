package app;

import java.util.ArrayList;

import io.javalin.http.Context;
import io.javalin.http.Handler;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Example Index HTML class using Javalin
 * <p>
 * Generate a static HTML page using Javalin
 * by writing the raw HTML into a Java String object
 *
 * @author Timothy Wiley, 2023. email: timothy.wiley@rmit.edu.au
 * @author Santha Sumanasekara, 2021. email: santha.sumanasekara@rmit.edu.au
 * @author Halil Ali, 2024. email: halil.ali@rmit.edu.au
 */

public class PageMission implements Handler {

    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/mission.html";

    @Override
    public void handle(Context context) throws Exception {
        // Create a simple HTML webpage in a String
        String html = "<html>";

        // Add some Head information
        html = html + "<head>" + 
               "<title>Our Mission</title>";

        // Add some CSS (external file)
        html = html + "<link rel='stylesheet' type='text/css' href='common.css' />";
        html = html + "</head>";

        // Add the body
        html = html + "<body>";

        // Add the topnav
        // This uses a Java v15+ Text Block
        html = html + """
            <div class='topnav'>
                <a href='/'>Homepage</a>
                <a href='mission.html'>Our Mission</a>
                <a href='page2A.html'>Sub Task 2.A</a>
                <a href='page2B.html'>Sub Task 2.B</a>
                <a href='page3A.html'>Sub Task 3.A</a>
                <a href='page3B.html'>Sub Task 3.B</a>
            </div>
        """;

        // Add header content block
        html = html + """
            <div class='header'>
                <h1>Our Mission</h1>
            </div>
        """;
      html = html + "<div class ='combined'>";
        // Add Div for page Content
        html = html + "<div class='mission'>";
        html = html + "<h2> Mission Statement </h2>";

        // Add HTML for the page content
        html = html + """
            <p>Our aim is to reduce food loss around the world as it is a major problem worldwide, affecting
            many people. According to OzHarvest, there is enough food that is made that can nourish 
            the entire world. Where one third of all food that is made is wasted. This is why we want to educate
            users on our website about this issue. Our website provides data of all ranges about the issue
            of food loss and will make people know how exactly food loss is happening. We aim to inspire our
            users to task action against this issue by becoming more informed about the problem, itself.</p>
            """;
        html = html + "<h2> Steps on how to use the website </h2>";
        html = html + """
                <ol>
                <li> Access any page through the elements on the Navigation bar </li>
                <li> Then, select a parametre, using either dropdown lists or by typing the parametres
                that you wish to enter </li>
                <li> After hitting submit/enter, the data will be presented in front of you
                to analyse and read </li>
                <li> Please select a relevant search which matches the parametre type (such as
                country for a country and etc) </li>
                <li> For advanced features such as sorting and from highest to smallest similarity, you
                just need to rely on the arrow on the dropdown list to implement these features.</li>
                </ol>
                """;
        ArrayList<Student> student1234 = getStudent();
        html = html + "<br><p><b>Authors</b>:<br> ";
        for (Student student: student1234) {
            html = html + student.getStudentName() + ", " + student.getStudentID() + "<br>";
        }
        html = html + "</p>";
        html = html + "</div>";
        
        ArrayList<Personas> personas123 = getPersonas();
        html = html + "<div class='personas'>";
        html = html + "<h2> Personas </h2>";         

        for (Personas persona1234 : personas123) {
            html = html + "<p> Name: " + persona1234.getName() + "</p>";
            html = html + "<p> Needs of " + persona1234.getName() + ": " + persona1234.getNeeds() + "</p>";
            html = html + "<p> Goals of " + persona1234.getName() + ": " + persona1234.getGoals() + "</p>";
            html = html + persona1234.getImage();
        }
        html = html + "</div>";
        html = html + "</div>";
        // Footer
        html = html + """
            <div class='footer'>
                <h2>Links to other pages</h2>
                <a href ='/'>Homepage</a>
                <a href='page2A.html'>Sub Task 2.A</a>
                <a href='page2B.html'>Sub Task 2.B</a>
                <a href='page3A.html'>Sub Task 3.A</a>
                <a href='page3B.html'>Sub Task 3.B</a>
            </div>
        """;
        

        // Finish the HTML webpage
        html = html + "</body>" + "</html>";
        

        // DO NOT MODIFY THIS
        // Makes Javalin render the webpage
        context.html(html);
    }

    public ArrayList<Personas> getPersonas() {
        // Create the ArrayList of Country objects to return
        ArrayList<Personas> persona = new ArrayList<Personas>(); 
        // Setup the variable for the JDBC connection
        Connection connection = null;

        try {
            // Connect to JDBC data base
            connection = DriverManager.getConnection(JDBCConnection.DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            // The Query
            String query = "SELECT pa.name, image, needs, goals FROM PERSONAATTRIBUTES AS PA JOIN PERSONAS AS p ON PA.name = p.name;";
            
            // Get Result
            ResultSet results = statement.executeQuery(query);

            // Process all of the results
            while (results.next()) {
                // Lookup the columns we need
                String name    = results.getString("name");
                byte[] imageBytes  = results.getBytes("image");
                String needs = results.getString("needs");
                String goals = results.getString("goals");

                // Create a Country Object
                Personas persona1 = new Personas(name, imageBytes, needs, goals);

                // Add the Country object to the array
                persona.add(persona1);
            }

            // Close the statement because we are done with it
            statement.close();
        } catch (SQLException e) {
            // If there is an error, lets just pring the error
            System.err.println(e.getMessage());
        } finally {
            // Safety code to cleanup
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                // connection close failed.
                System.err.println(e.getMessage());
            }
        }

        // Finally we return all of the countries
        return persona;
    }
    public ArrayList<Student> getStudent() {
        // Create the ArrayList of Country objects to return
        ArrayList<Student> student = new ArrayList<Student>(); 
        // Setup the variable for the JDBC connection
        Connection connection = null;

        try {
            // Connect to JDBC data base
            connection = DriverManager.getConnection(JDBCConnection.DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            // The Query
            String query = "SELECT studentNumber, name FROM STUDENT;";
            
            // Get Result
            ResultSet results = statement.executeQuery(query);

            // Process all of the results
            while (results.next()) {
                // Lookup the columns we need
                String name = results.getString("name");
                String id = results.getString("studentNumber");
                
                // Create a Country Object
                Student student123 = new Student(name, id);

                // Add the Country object to the array
                student.add(student123);
            }

            // Close the statement because we are done with it
            statement.close();
        } catch (SQLException e) {
            // If there is an error, lets just pring the error
            System.err.println(e.getMessage());
        } finally {
            // Safety code to cleanup
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                // connection close failed.
                System.err.println(e.getMessage());
            }
        }

        // Finally we return all of the countries
        return student;
    }

}
