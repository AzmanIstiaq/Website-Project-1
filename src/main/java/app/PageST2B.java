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

public class PageST2B implements Handler {

    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/page2B.html";

    @Override
    public void handle(Context context) throws Exception {
        // Create a simple HTML webpage in a String
        String html = "<html>";

        // Add some Head information
        html = html + "<head>" + 
               "<title>Subtask 2.2</title>";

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
                <h1>Subtask 2.B</h1>
            </div>
        """;

        // Add Div for page Content
        html = html + "<div class='content'>";
        html = html + "<h2>Comparison by Year</h2>";
        html = html + "<form action='/page2B.html' method='post'>";



        // Add HTML for the page content
        html = html + "   <div class='form-group'>";
        html = html + "      <label for='startyear_drop'>Select the start year:</label>";
        html = html + "      <select id='startyear_drop' name='startyear_drop'>";
        int size = getYear().size();
        
        for (int i = 0; i < size; ++i) {
            html = html + " <option>" + getYear().get(i) + "</option>";
        }
        html = html + "      </select>";
        html = html + "   </div>";

        html = html + "   <div class='form-group1'>";
        html = html + "      <label for='endyear_drop'>Select the end year:</label>";
        html = html + "      <select id='endyear_drop' name='endyear_drop'>";
        
        for (int i = 0; i < size; ++i) {
            html = html + " <option>" + getYear().get(i) + "</option>";
        }
        html = html + "      </select>"; 

        html = html + "   <div class='form-group2'>";
        html = html + "      <label for='foodgroup_drop'>Select your Food Group:</label>";
        html = html + "      <select id='foodgroup_drop' name='foodgroup_drop' multiple>";
        int size1 = getFoodGroup().size();
        
        for (int i = 0; i < size1; ++i) {
            html = html + " <option>" + getFoodGroup().get(i) + "</option>";
        }
        html = html + "      </select>"; 

        html = html + "   <button type='submit' class='btn btn-primary'>Submit</button>";

        html = html + "</form>";

        // Close Content div
        html = html + "</div>";
        
        html = html + "   <div class='form-group4'>";
        html = html + "      <label for='activity_drop'>Activity:</label>";
        html = html + "      <select id='activity_drop' name='activity_drop'>";
        int size2 = getActivity().size();
        
        for (int i = 0; i < size2; ++i) {
            html = html + " <option>" + getActivity().get(i) + "</option>";
        }
        html = html + "      </select>";
        html = html + "   </div>";

        html = html + "   <div class='form-group1'>";
        html = html + "      <label for='supplystage_drop'>Supply stage:</label>";
        html = html + "      <select id='supplystage_drop' name='supplystage_drop'>";
        
        for (int i = 0; i < size; ++i) {
            html = html + " <option>" + getYear().get(i) + "</option>";
        }
        html = html + "      </select>"; 

        html = html + "   <button type='submit' class='btn btn-primary'>Submit</button>";

        html = html + "</form>";

        // Close Content div
        html = html + "</div>";


        // Footer
        html = html + """
            <div class='footer'>
                <p>COSC2803 - Studio Project Starter Code (Apr24)</p>
            </div>
        """;

        // Finish the HTML webpage
        html = html + "</body>" + "</html>";
        

        // DO NOT MODIFY THIS
        // Makes Javalin render the webpage
        context.html(html);
    }


    public ArrayList<Integer> getYear() {
        ArrayList<Integer> years = new ArrayList<Integer>();

        // Setup the variable for the JDBC connection
        Connection connection = null;

        try {
            // Connect to JDBC data base
            connection = DriverManager.getConnection(JDBCConnection.DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            // The Query
            String query = "SELECT year FROM Date;";
            System.out.println(query);

            // Get Result
            ResultSet results = statement.executeQuery(query);

            // Process all of the results
            while (results.next()) {
                int year = results.getInt("year");

                years.add(year);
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

        // Finally we return all of the movies
        return years;
    }

    public ArrayList<String> getFoodGroup() {
        ArrayList<String> foodGroup = new ArrayList<String>();

        // Setup the variable for the JDBC connection
        Connection connection = null;

        try {
            // Connect to JDBC data base
            connection = DriverManager.getConnection(JDBCConnection.DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            // The Query
            String query = "SELECT commodityName FROM COMMODITY WHERE cpcCode IN (11, 12, 13, 14, 15, 16, 17, 18, 19, 21, 22, 23, 24, 29, 32, 211, 212, 213, 214, 215, 216, 217, 218, 219, 221, 222, 223, 231, 232, 233, 234, 235, 236, 237, 239, 241, 242, 243, 244, 250, 261);";
            System.out.println(query);

            // Get Result
            ResultSet results = statement.executeQuery(query);

            // Process all of the results
            while (results.next()) {
                String group = results.getString("commodityName");

                foodGroup.add(group);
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

        // Finally we return all of the movies
        return foodGroup;
    }

    public ArrayList<String> getActivity() {
        ArrayList<String> activity = new ArrayList<String>();

        // Setup the variable for the JDBC connection
        Connection connection = null;

        try {
            // Connect to JDBC data base
            connection = DriverManager.getConnection(JDBCConnection.DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            // The Query
            String query = "SELECT DISTINCT activityName FROM foodlossdata WHERE ACTIVITYNAME != '';";
            System.out.println(query);

            // Get Result
            ResultSet results = statement.executeQuery(query);

            // Process all of the results
            while (results.next()) {
                String name = results.getString("activityName");

                activity.add(name);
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

        // Finally we return all of the movies
        return activity;
    }
    
    // public ArrayList<String> getStage() {
    //     ArrayList<String> stage = new ArrayList<String>();

    //     // Setup the variable for the JDBC connection
    //     Connection connection = null;

    //     try {
    //         // Connect to JDBC data base
    //         connection = DriverManager.getConnection(JDBCConnection.DATABASE);

    //         // Prepare a new SQL Query & Set a timeout
    //         Statement statement = connection.createStatement();
    //         statement.setQueryTimeout(30);

    //         // The Query
    //         String query = "SELECT DISTINCT activityName FROM foodlossdata WHERE ACTIVITYNAME != '';";
    //         System.out.println(query);

    //         // Get Result
    //         ResultSet results = statement.executeQuery(query);

    //         // Process all of the results
    //         while (results.next()) {
    //             String name = results.getString("activityName");

    //             activity.add(name);
    //         }

    //         // Close the statement because we are done with it
    //         statement.close();
    //     } catch (SQLException e) {
    //         // If there is an error, lets just pring the error
    //         System.err.println(e.getMessage());
    //     } finally {
    //         // Safety code to cleanup
    //         try {
    //             if (connection != null) {
    //                 connection.close();
    //             }
    //         } catch (SQLException e) {
    //             // connection close failed.
    //             System.err.println(e.getMessage());
    //         }
    //     }

    //     // Finally we return all of the movies
    //     return activity;
    // }
}
