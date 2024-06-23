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
        html = html + "<head <head <link rel=\"preconnect\" href=\"https://fonts.googleapis.com\">\r\n" + //
                        "<link rel=\"preconnect\" href=\"https://fonts.gstatic.com\" crossorigin>\r\n" + //
                        "<link href=\"https://fonts.googleapis.com/css2?family=Montserrat:ital,wght@0,100..900;1,100..900&family=Poppins:ital,wght@0,100;0,200;0,300;0,400;0,500;0,600;0,700;0,800;0,900;1,100;1,200;1,300;1,400;1,500;1,600;1,700;1,800;1,900&display=swap\" rel=\"stylesheet\"<link rel=\"preconnect\" href=\"https://fonts.googleapis.com\">\r\n" + //
                        "<link rel=\"preconnect\" href=\"https://fonts.gstatic.com\" crossorigin>\r\n" + //
                        "<link href=\"https://fonts.googleapis.com/css2?family=Montserrat:ital,wght@0,100..900;1,100..900&family=Poppins:ital,wght@0,100;0,200;0,300;0,400;0,500;0,600;0,700;0,800;0,900;1,100;1,200;1,300;1,400;1,500;1,600;1,700;1,800;1,900&display=swap\" rel=\"stylesheet\">" + 
               "<title>Subtask 3.2</title>";

        // Add some CSS (external file)
        html = html + "<link rel='stylesheet' type='text/css' href='common.css' />";
        html = html + "</head>";

        // Add the body
        html = html + "<body>";
        html = html + "<div class='container'>";

        // Add the topnav
        // This uses a Java v15+ Text Block
        html = html + """
            <div class='topnav'>
                <div class='logo'>
                <a href='/'><img src='website-logo.png'>
                </div>
                <div class='navMenu'>
                <a href='/'>Homepage</a>
                <a href='mission.html'>Our Mission</a>
                <a href='page2A.html'>Country Yearly Comparison</a>
                <a href='page2B.html'>Food Group Yearly Comparison</a>
                <a href='page3A.html'>Country Similarity</a>
                <a href='page3B.html'>Food Group Similarity</a>
                </div>
            </div>
        """;

        JDBCConnection jdbc = new JDBCConnection();
        ArrayList<String> commodities = jdbc.getCommodity();
        // Add header content block
        // html = html + """
        //     <div class='header'>
        //         <h1>Food Group Similarity</h1>
        //     </div>
        // """;

        // Add Div for page Content
        html = html + "<div class='content'>";
        html = html + "<h2>Similarity for Food Groups/Commodities</h2>";
        html = html + "<form action='/page3B.html' method='post'>";

        // Add HTML for the page content
        html = html + "   <div class='form-group'>";
        html = html + "      <label for='commodity_drop'>Food product:</label>";
        html = html + "      <select id='commodity_drop' name='commodity_drop'>";
        html = html + "<option value= selected disabled hidden>--Select--</option>";
                
        for (String commodity : commodities) {
            html = html + " <option>" + commodity + "</option>";
        }
        html = html + "</select>"; 
        html = html + "</div>";

        html = html + "   <div class='form-group'>";
        html = html + "      <label for='similarity_drop'>Similarity by:</label>";
        html = html + "      <select id='similarity_drop' name='similarity_drop'>";
        html = html + "<option value= selected disabled hidden>--Select--</option>";

            html = html + " <option>" + "The ratio of food loss to food waste" + "</option>";
            html = html + " <option>" + "The highest percentage of food loss/waste product" + "</option>";
            html = html + " <option>" + "The lowest percentage of food loss/waste product" + "</option>";
            html = html + "</select>"; 
        html = html + "   </div>";

        html = html + "   <div class='form-group'>";
        html = html + "      <label for='number_textbox'>Number of food groups</label>";
        html = html + "      <input class='form-control' id='number_textbox' name='number_textbox'>";
        html = html + "   </div>";

        html = html + "<div class='button-container'>";
        html = html + "   <button type='submit' class='btn btn-primary'>Submit</button>";
        html = html + "</div>";

        html = html + "</form>";

        // Close Content div
        html = html + "</div>";

        String number_text = context.formParam("number_textbox");
        String sim_drop = context.formParam("similarity_drop");
        String commodity_drop = context.formParam("commodity_drop");

        if (commodity_drop != null && sim_drop != null && (number_text != null && !number_text.trim().isEmpty())){
        number_text = number_text.trim();
            try {
            if (Integer.valueOf(number_text) <= 22 && Integer.valueOf(number_text) >= 0 && !number_text.equals("-0")) {
            html = html + outputRecord(commodity_drop, sim_drop, number_text);
            }
            else {
            html = html + "<h3>Select an appropriate amount of groups (0 - 22)</h3>";
            }
        } catch (NumberFormatException e) {
            html = html + "<h3>Select an appropriate amount of groups (0 - 22)</h3>";
        }
        }
        else {
            html = html + "<h3>Please fill in all fields</h3>";
        }
        html = html + "</div>";


        // Footer
        html = html + """
            <div class='footer'>
                <h2>Links to other pages</h2>
                <div class="footer-links">
                <a href ='/'>Homepage</a>
                <a href='mission.html'>Our Mission</a>
                <a href='page2A.html'>Country Yearly Comparison</a>
                <a href='page2B.html'>Food Group Yearly Comparison</a>
                <a href='page3A.html'>Country Similarity</a>
                <div>
                </div>
        """;
        // Finish the HTML webpage
        html = html + "</body>" + "</html>";
        

        // DO NOT MODIFY THIS
        // Makes Javalin render the webpage
        context.html(html);
    }



    public String outputRecord (String commodity, String sim, String num) {
        String html = "";
        html = html + "<h2> Similarity Analysis </h2>";

        if (Integer.valueOf(num) == 0) {
            if (sim.equals("The highest percentage of food loss/waste product")) {
                html = html + "<h3>" + getSelected(sim, commodity) + "%</h3><br></br>";
            }
            else if (sim.equals("The lowest percentage of food loss/waste product")){
                html = html + "<h3>" + getSelected(sim, commodity) + "%</h3><br></br>";
            }
            else if (sim.equals("The ratio of food loss to food waste")) {
                html = html + "<h3>" + getSelected(sim, commodity) + "</h3><br></br>";
            }
        }

        else {
        ArrayList<String> records = getRecords(commodity, sim, num);

        if (sim.equals("The highest percentage of food loss/waste product")) {
            html = html + "<h3>" + getSelected(sim, commodity) + "%</h3><br></br>";
        html = html + "<table><tr>" +
        "<th>Food group</th>" +
        "<th>Highest Loss</th>"  +
        "<th>Similarity Score (Most similar to least)</th>" +
        "<th>Similarity Score Calculation for chosen 'similarity by' (Highest loss)</th></tr>";
        }
        else if (sim.equals("The lowest percentage of food loss/waste product")) {
            html = html + "<h3>" + getSelected(sim, commodity) + "%</h3><br></br>";
            html = html + "<table><tr>" +
            "<th>Food group</th>" +
            "<th>Lowest Loss</th>" +
           "<th>Similarity Score (Most similar to least)</th>" +
           "<th>Similarity Score Calculation for chosen 'similarity by' (Lowest loss)</th></tr>";
        }
        else if (sim.equals("The ratio of food loss to food waste")) {
            html = html + "<h3>" + getSelected(sim, commodity) + "</h3><br></br>";
            html = html + "<table><tr>" +
            "<th>Food group</th>" +
            "<th>Ratio</th>" +
            "<th>Similarity Score (Most similar to least)</th>" +
           "<th>Similarity Score Calculation for chosen 'similarity by' (Ratio)</th></tr>";
        }
        

        for (String info : records) {
               html = html + info;
        }
    
        html = html + "</table>";
    }
     

        return html;
}
    
    public static ArrayList<String> getRecords(String commodity, String sim, String number) {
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
            String query = "SELECT otherGroups.foodGroupName, max2, ABS(max2 - max1) AS sim, max1, otherGroups.foodGroupCode " +
                                " FROM " +
                                "(SELECT MAX(lossPercentage) AS max1, c.foodGroupCode" +
                                " FROM FOODLOSSDATA AS f1" +
                                " JOIN commodity AS c ON c.cpcCode = f1.cpcCode" +
                                " WHERE c.foodGroupCode = (" +
                                "SELECT foodGroupCode" + 
                                " FROM commodity" +
                                " WHERE commodityName = '" + commodity + "'" + 
                                ")" +
                                " GROUP BY c.foodGroupCode) AS selected " +
                                "JOIN " +
                                "(SELECT c.foodGroupCode, f.foodGroupName, " +
                                "  MAX(f1.lossPercentage) AS max2" +
                                " FROM FOODLOSSDATA AS f1" + 
                                " JOIN commodity AS c ON c.cpcCode = f1.cpcCode" + 
                                " JOIN foodGroup AS f ON f.foodGroupcpc = c.foodGroupcode" + 
                                " WHERE c.foodGroupCode != (" + 
                                "    SELECT foodGroupCode" + 
                                "    FROM commodity" + 
                                "    WHERE commodityName = '" + commodity + "'" + 
                                ")" + "OR c.foodGroupCode = (" +
                                "SELECT foodGroupCode " +
                                "FROM commodity " +
                                "WHERE commodityName = '" + commodity + "')" +
                                " GROUP BY f.foodGroupName)" +
                                " AS otherGroups" + 
                                " WHERE otherGroups.foodGroupCode != (" + 
                                "    SELECT foodGroupCode" + 
                                "    FROM commodity" + 
                                "    WHERE commodityName = '" + commodity + "'" + 
                                ")" +
                                " ORDER BY sim ASC " +
                                "LIMIT " + number;
            System.out.println(query);

            // Get Result
            ResultSet results = statement.executeQuery(query);
            
            // Process all of the results
            while (results.next()) {
                String calculationForSim = "<u>How it was calculated:</u><br> Absolute Value of " + String.format("%.2f", results.getDouble("max2")) + " MINUS " + String.format("%.2f", results.getDouble("max1")) + "";
                
                 String record1 = "<tr>" +
                "<td><b>Food group for comparison: </b>" + results.getString("foodGroupName") + "</td>" +
                "<td>" + String.format("%.2f", results.getDouble("max2")) + "%</td>" +
                "<td>" + String.format("%.2f", results.getDouble("sim")) + "</td>" +
                "<td>" + calculationForSim + "</td>";

                record.add(record1);   
                
            }
        }
        else if (sim.equals("The lowest percentage of food loss/waste product")) {
            String query = "SELECT otherGroups.foodGroupName, low2, ABS(low2 - low1) AS sim, low1, otherGroups.foodGroupCode " +
            " FROM " +
            " (SELECT MIN(lossPercentage) AS low1, c.foodGroupCode" +
            " FROM FOODLOSSDATA AS f1" +
            " JOIN commodity AS c ON c.cpcCode = f1.cpcCode" +
            " WHERE c.foodGroupCode = (" +
            "SELECT foodGroupCode" + 
            " FROM commodity" +
            " WHERE commodityName = '" + commodity + "'" + 
            ")" +
            " GROUP BY c.foodGroupCode) AS selected " +
            "JOIN " +
            "(SELECT c.foodGroupCode, f.foodGroupName, " +
            "  MIN(f1.lossPercentage) AS low2" +
            " FROM FOODLOSSDATA AS f1" + 
            " JOIN commodity AS c ON c.cpcCode = f1.cpcCode" + 
            " JOIN foodGroup AS f ON f.foodGroupcpc = c.foodGroupcode" + 
            " WHERE c.foodGroupCode != (" + 
            "    SELECT foodGroupCode" + 
            "    FROM commodity" + 
            "    WHERE commodityName = '" + commodity + "'" + 
            ")" + "OR c.foodGroupCode = (" +
            "SELECT foodGroupCode " +
            "FROM commodity " +
            "WHERE commodityName = '" + commodity + "')" +
            " GROUP BY f.foodGroupName)" +
            " AS otherGroups" + 
            " WHERE otherGroups.foodGroupCode != (" + 
                                "    SELECT foodGroupCode" + 
                                "    FROM commodity" + 
                                "    WHERE commodityName = '" + commodity + "'" + 
                                ")" +
            " ORDER BY sim ASC " +
            "LIMIT " + number;
            System.out.println(query);

            // Get Result
            ResultSet results = statement.executeQuery(query);
        
            // Process all of the results
            while (results.next()) {
                
                String calculationForSim = "<u>How it was calculated:</u><br> Absolute Value of " + String.format("%.2f", results.getDouble("low2")) + " MINUS " + String.format("%.2f", results.getDouble("low1")) + "";
                
                 String record1 = "<tr>" +
                "<td><b>Food group for comparison: </b>" + results.getString("foodGroupName") + "</td>" +
                "<td>" + String.format("%.2f", results.getDouble("low2")) + "%</td>" +
                "<td>" + String.format("%.2f", results.getDouble("sim")) + "</td>" +
                "<td>" + calculationForSim + "</td>";
                record.add(record1);   
                
            }
        }
        else if (sim.equals("The ratio of food loss to food waste")) {
            String query = 
            
"SELECT unselectedFoodWaste.foodGroupName, (unselectedFoodLoss.avgFoodLoss/unselectedFoodWaste.avgFoodWaste) AS ratio, " +
"ABS((unselectedFoodLoss.avgFoodLoss/unselectedFoodWaste.avgFoodWaste) - (selectedFoodLoss.avgFoodLoss1/selectedFoodWaste.avgFoodWaste1)) AS sim, (selectedFoodLoss.avgFoodLoss1/selectedFoodWaste.avgFoodWaste1) AS actual, unselectedFoodWaste.foodGroupCode "  +
"FROM " +
"(SELECT AVG(f1.lossPercentage) AS avgFoodLoss, f.foodGroupName " +
"FROM FOODLOSSDATA AS f1 " +
"JOIN commodity AS c ON c.cpcCode = f1.cpcCode " +
"JOIN foodGroup AS f ON f.foodGroupcpc = c.foodGroupcode " +
"WHERE c.foodGroupCode IN ( " +
"SELECT foodGroupCode " +
"FROM commodity " +
"WHERE commodityName != '" + commodity + "') " +
"AND f1.stage IN ('Harvest', 'Farm', 'Storage') " +
"GROUP BY f.foodGroupName) AS unselectedFoodLoss " +

"JOIN " +

"(SELECT AVG(lossPercentage) AS avgFoodWaste, f.foodGroupName, c.foodGroupCode " +
"FROM FOODLOSSDATA AS f1 " +
"JOIN commodity AS c ON c.cpcCode = f1.cpcCode " +
"JOIN foodGroup AS f ON f.foodGroupcpc = c.foodGroupcode " +
"WHERE c.foodgroupcode IN ( " +
"SELECT foodgroupcode FROM commodity " +
"WHERE commodityName != '" + commodity + "') AND f1.stage NOT IN ('Harvest', 'Farm', 'Storage') " +
"GROUP BY f.foodGroupName) AS unselectedFoodWaste " +
"ON unselectedFoodLoss.foodGroupName = unselectedFoodWaste.foodGroupName " +

"LEFT JOIN " +

"(SELECT AVG(f1.lossPercentage) AS avgFoodLoss1, f.foodGroupName AS foodGroupName " +
"FROM FOODLOSSDATA AS f1 " +
"JOIN commodity AS c ON c.cpcCode = f1.cpcCode " +
"JOIN foodGroup AS f ON f.foodGroupcpc = c.foodGroupcode " +
"WHERE c.foodgroupcode IN ( " +
"SELECT foodgroupcode FROM commodity " +
"WHERE commodityName = '" + commodity + "') " +
    "AND f1.stage IN ('Harvest', 'Farm', 'Storage') " +
"GROUP BY f.foodGroupName) AS selectedFoodLoss  " +
"LEFT JOIN  " +
"(SELECT AVG(f1.lossPercentage) AS avgFoodWaste1, f.foodGroupName AS foodGroupName " +
"FROM FOODLOSSDATA AS f1 " +
"JOIN commodity AS c ON c.cpcCode = f1.cpcCode " +
"JOIN foodGroup AS f ON f.foodGroupcpc = c.foodGroupcode " +
"WHERE c.foodgroupcode IN ( " +
"SELECT foodgroupcode FROM commodity " +
"WHERE commodityName = '" + commodity + "') " +
    "AND f1.stage NOT IN ('Harvest', 'Farm', 'Storage') " +
"GROUP BY f.foodGroupName) AS selectedFoodWaste  " +

"WHERE unselectedFoodWaste.foodgroupcode NOT IN ( " + 
    "SELECT foodgroupcode FROM commodity " +
    "WHERE commodityName = '" + commodity + "') " +

"ORDER BY  " +
"sim LIMIT " + number;


// THE IF ELSE FOR SQL WAS SEEN ON W3SCHOOLS WEBSITE: www.w3schools.com. (n.d.). SQL CASE Statement. [online] Available at: https://www.w3schools.com/sql/sql_case.asp.
/// W3SCHOOLS TALK ABOUT THIS: https://www.w3schools.com/sql/ (FOR ALL THE QUERIES)

            // Get Result
            ResultSet results = statement.executeQuery(query);
            while (results.next()) {
                
                double real = results.getDouble("actual");
                String calculationForSim = "<u>How it was calculated:</u><br> Absolute Value of " + String.format("%.2f", results.getDouble("ratio")) + " MINUS " + String.format("%.2f", real) + "";
                String record1 = "<tr>" +
                "<td><b>Food group for comparison: </b>" + results.getString("foodGroupName") + "</td>" +
                "<td>" + String.format("%.2f", results.getDouble("ratio")) + "</td>" +
                "<td>" + String.format("%.2f", (results.getDouble("sim"))) + "</td>"
                + "<td>" + calculationForSim + "</td>";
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

    public String getSelected(String chosen, String commodity) {
        // ArrayList<String> selected = new ArrayList<String>();

        // Setup the variable for the JDBC connection
        Connection connection = null;
        String result = "";
        try {
            // Connect to JDBC data base
            connection = DriverManager.getConnection(JDBCConnection.DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);
            // The Query
            if (chosen.equals("The ratio of food loss to food waste")) {
            String query = "SELECT selectedFoodWaste.foodGroupName, (selectedFoodLoss.avgFoodLoss1/selectedFoodWaste.avgFoodWaste1) AS ratio" +
                                " FROM " +
                                "(SELECT AVG(f1.lossPercentage) AS avgFoodLoss1, f.foodGroupName AS foodGroupName" + 
                                "    FROM FOODLOSSDATA AS f1" +
                                "    JOIN commodity AS c ON c.cpcCode = f1.cpcCode" + 
                                "    JOIN foodGroup AS f ON f.foodGroupcpc = c.foodGroupcode" + 
                                "    WHERE c.foodgroupcode IN (" +
                                "    SELECT foodgroupcode FROM commodity" +
                                "    WHERE commodityName = '" + commodity + "')" +
                                "    AND f1.stage IN ('Harvest', 'Farm', 'Storage')" + 
                                "    GROUP BY f.foodGroupName) AS selectedFoodLoss " +
                                "LEFT JOIN " +
                                "(SELECT AVG(f1.lossPercentage) AS avgFoodWaste1, f.foodGroupName AS foodGroupName" +
                                "    FROM FOODLOSSDATA AS f1" + 
                                "    JOIN commodity AS c ON c.cpcCode = f1.cpcCode" +
                                "    JOIN foodGroup AS f ON f.foodGroupcpc = c.foodGroupcode" +
                                "    WHERE c.foodgroupcode IN (" +
                                "    SELECT foodgroupcode FROM commodity" +
                                "    WHERE commodityName = '" + commodity + "')" +
                                "    AND f1.stage NOT IN ('Harvest', 'Farm', 'Storage')" +
                                "    GROUP BY f.foodGroupName) AS selectedFoodWaste ";
            System.out.println(query);

            // Get Result
            ResultSet results = statement.executeQuery(query);

            // Process all of the results
            while (results.next()) {
                String foodGroup = results.getString("foodGroupName");
                String ratio = String.format("%.2f", results.getDouble("ratio"));
                result = 
                "Your selected food commodity's (" + commodity + "'s) Food Group is " + foodGroup + " and its ratio is " + ratio;
                
            }
        }

        else if (chosen.equals("The highest percentage of food loss/waste product")) {
            String query = "SELECT MAX(f1.lossPercentage) AS max, foodGroupName " +
            " FROM FOODLOSSDATA AS f1 " +
            "JOIN commodity AS c ON c.cpcCode = f1.cpcCode " +
            "JOIN foodGroup AS f ON f.foodGroupCpc = c.foodGroupCode " +
            "WHERE c.foodGroupCode = ( " +
            "SELECT foodGroupCode " +
            "FROM commodity " +
            "WHERE commodityName = '" + commodity + "' " +
            ") " +
            "GROUP BY c.foodGroupCode;";

            System.out.println(query);

            // Get Result
            ResultSet results = statement.executeQuery(query);
            // Process all of the results
            while (results.next()) {
                String max = String.format("%.2f", results.getDouble("max"));
                String foodGroup = results.getString("foodGroupName");
                result = 
                "Your selected food commodity's (" + commodity + "'s)  Food Group is " + foodGroup + " with a highest loss of " + max;
                // selected.add(result);
            }
        }

        
        else if (chosen.equals("The lowest percentage of food loss/waste product")) {
            String query = "SELECT MIN(f1.lossPercentage) AS min, foodGroupName " +
            " FROM FOODLOSSDATA AS f1 " +
            "JOIN commodity AS c ON c.cpcCode = f1.cpcCode " +
            "JOIN foodGroup AS f ON f.foodGroupCpc = c.foodGroupCode " +
            "WHERE c.foodGroupCode = ( " +
            "SELECT foodGroupCode " +
            "FROM commodity " +
            "WHERE commodityName = '" + commodity + "' " +
            ") " +
            "GROUP BY c.foodGroupCode;";

            System.out.println(query);

            // Get Result
            ResultSet results = statement.executeQuery(query);

            // Process all of the results
            while (results.next()) {
                String min = String.format("%.2f", results.getDouble("min"));
                String foodGroup = results.getString("foodGroupName");
                result = 
                "Your selected food commodity's (" + commodity + "'s)  Food Group is " + foodGroup + " with a lowest loss of " + min;
                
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

        // Finally we return all of the movies
        return result;
    }


}
