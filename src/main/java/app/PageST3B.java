package app;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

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

public class PageST3B implements Handler {

    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/page3B.html";

    @Override
    public void handle(Context context) throws Exception {
        // Create a simple HTML webpage in a String
        String html = "<html>";

        // Add some Head information
        html = html + "<head>" + 
               "<title>Subtask 3.2</title>";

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

        JDBCConnection jdbc = new JDBCConnection();
        ArrayList<String> commodities = jdbc.getCommodity();
        // Add header content block
        html = html + """
            <div class='header'>
                <h1>Subtask 3.B</h1>
            </div>
        """;

        // Add Div for page Content
        html = html + "<div class='content'>";
        html = html + "<h2>Similarity</h2>";
        html = html + "<form action='/page3B.html' method='post'>";

        // Add HTML for the page content
        html = html + "   <div class='form-group'>";
        html = html + "      <label for='commodity_drop'>Food product:</label>";
        html = html + "      <select id='commodity_drop' name='commodity_drop'>";
                
        for (String commodity : commodities) {
            html = html + " <option>" + commodity + "</option>";
        }
        html = html + "</select>"; 
        html = html + "</div>";

        html = html + "   <div class='form-group'>";
        html = html + "      <label for='similarity_drop'>Similarity by:</label>";
        html = html + "      <select id='similarity_drop' name='similarity_drop'>";

            html = html + " <option>" + "The ratio of food loss to food waste" + "</option>";
            html = html + " <option>" + "The highest percentage of food loss/waste product" + "</option>";
            html = html + " <option>" + "The lowest percentage of food loss/waste product" + "</option>";
            html = html + "</select>"; 
        html = html + "   </div>";

        html = html + "   <div class='form-group'>";
        html = html + "      <label for='number_textbox'>Number of food groups</label>";
        html = html + "      <input class='form-control' id='number_textbox' name='number_textbox'>";
        html = html + "   </div>";

        html = html + "   <button type='submit' class='btn btn-primary'>Submit</button>";

        html = html + "</form>";

        // Close Content div
        html = html + "</div>";

        // String number_text = context.formParam("number_textbox");
        String sim_drop = context.formParam("similarity_drop");
        String commodity_drop = context.formParam("commodity_drop");

        if (commodity_drop != null && sim_drop != null) {
            html = html + outputRecord(commodity_drop, sim_drop);
        }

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



    public String outputRecord (String commodity, String sim) {
        String html = "";
        html = html + "<h2> Loss Percent Analysis </h2>";


        ArrayList<String> records = getRecords(commodity, sim);

        if (sim.equals("The highest percentage of food loss/waste product")) {
        html = html + "<table><tr>" +
        "<th>Food group</th>" +
        "<th>Highest Loss</th></tr>";
        }
        else if (sim.equals("The lowest percentage of food loss/waste product")) {
            html = html + "<table><tr>" +
            "<th>Food group</th>" +
            "<th>Lowest Loss</th></tr>";
        }
        else if (sim.equals("The ratio of food loss to food waste")) {
            html = html + "<table><tr>" +
            "<th>Food group</th>" +
            "<th>Ratio</th></tr>";
        }
        

        for (String info : records) {
               html = html + info;
        }
    
        html = html + "</table>";
     

        return html;
}
    
    public static ArrayList<String> getRecords(String commodity, String sim) {
        ArrayList<String> record = new ArrayList<String>();

        Connection connection = null;

        try {
            // Connect to JDBC data base
            connection = DriverManager.getConnection(JDBCConnection.DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            // The Query
            if (sim.equals("The highest percentage of food loss/waste product")) {
            String query = "SELECT MAX(f1.lossPercentage) AS max, foodGroupName" +
            " FROM FOODLOSSDATA AS f1" +
            " JOIN commodity AS c ON c.cpcCode = f1.cpcCode" + 
            " JOIN foodGroup AS f ON f.foodGroupCpc = c.foodGroupCode" +
            " WHERE c.foodGroupCode = (" +
            " SELECT foodGroupCode" +
            " FROM commodity" +
            " WHERE commodityName = '" + commodity + "'" +
            ")" + 
            "GROUP BY c.foodGroupCode;";
            System.out.println(query);

            // Get Result
            ResultSet results = statement.executeQuery(query);

            // Process all of the results
            while (results.next()) {
                String record1 = "<tr>" +
                "<td>" + results.getString("foodGroupName") + "</td>" +
                "<td>" + results.getString("max") + "%</td>";
                record.add(record1);
            }
        }
        else if (sim.equals("The lowest percentage of food loss/waste product")) {
            String query = "SELECT MIN(f1.lossPercentage) AS min, foodGroupName" +
            " FROM FOODLOSSDATA AS f1" +
            " JOIN commodity AS c ON c.cpcCode = f1.cpcCode" + 
            " JOIN foodGroup AS f ON f.foodGroupCpc = c.foodGroupCode" +
            " WHERE c.foodGroupCode = (" +
            " SELECT foodGroupCode" +
            " FROM commodity" +
            " WHERE commodityName = '" + commodity + "'" +
            ")" + 
            "GROUP BY c.foodGroupCode;";
            System.out.println(query);

            // Get Result
            ResultSet results = statement.executeQuery(query);

            // Process all of the results
            while (results.next()) {
                String record1 = "<tr>" +
                "<td>" + results.getString("foodGroupName") + "</td>" +
                "<td>" + results.getString("min") + "</td>";
                record.add(record1);
            }
        }
        else if (sim.equals("The ratio of food loss to food waste")) {
            String query = "SELECT AVG(f1.lossPercentage) AS avg, foodGroupName" +
            " FROM FOODLOSSDATA AS f1" +
            " JOIN commodity AS c ON c.cpcCode = f1.cpcCode" +
            " JOIN foodGroup AS f ON f.foodGroupCpc = c.foodGroupCode" +
            " WHERE c.foodGroupCode = (" +
            " SELECT foodGroupCode" +
            " FROM commodity" +
            " WHERE commodityName = '" + commodity + "'" +
            ")" + 
            "GROUP BY c.foodGroupCode;";
            System.out.println(query);

            // Get Result
            ResultSet results = statement.executeQuery(query);

            // Process all of the results
            while (results.next()) {
                String record1 = "<tr>" +
                "<td>" + results.getString("foodGroupName") + "</td>" +
                "<td>" + results.getString("avg") + "</td>";
                record.add(record1);
            }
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

        return record;
    }
}
