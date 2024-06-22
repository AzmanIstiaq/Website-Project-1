package app;

import java.util.ArrayList;
import java.util.List;

import javax.swing.plaf.synth.Region;

import io.javalin.http.Context;
import io.javalin.http.Handler;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DecimalFormat;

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

public class PageST3A implements Handler {

    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/page3A.html";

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
               "<title>Subtask 3.1</title>";

        // Add some CSS (external file)
        html = html + "<link rel='stylesheet' type='text/css' href='common.css' />";
        html = html + "</head>";

        // Add the body
        html = html + "<body>";

        // Add the topnav
        // This uses a Java v15+ Text Block
        html = html + """
            <div class='topnav'>
                <div class='logo'>
                <a href="/"><img src='website-logo.png'>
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

        html = html + """
            <div class='header'>
                <h1>Country Similarity</h1>
            </div>
        """;

                // Add Div for page Content
                html = html + "<div class='content'>";
                html = html + "<h2>Similarity for food Countries/Regions</h2>";
                html = html + "<form action='/page3A.html' method='post'>";
        
                JDBCConnection jdbc = new JDBCConnection();
                ArrayList<Integer> years = jdbc.getYear();
                ArrayList<String> country = jdbc.getCountryName();
                ArrayList<String> region = jdbc.getRegionName();
        
                // Add HTML for the page content
                html = html + "   <div class='form-group'>";
                html = html + "      <label for='year_drop'>Select the year:</label>";
                html = html + "      <select id='year_drop' name='year_drop'>";
                html = html + "<option value=\"\" selected disabled hidden>--Select--</option>";
                
                for (int year : years) {
                    html = html + " <option>" + year + "</option>";
                }
                html = html + "      </select>";
                html = html + "   </div>";
        
                html = html + "   <div class='form-group'>";
                html = html + "      <label for='countryregionname_drop'>Select Country/Region:</label>";
                html = html + "      <select id='countryregionname_drop' name='countryregionname_drop'>";
                html = html + "<option value=\"\" selected disabled hidden>--Select--</option>";
                html = html + "<option disabled class='disabled-options'>Country</option>";      
                for (String countryName : country) {
                    html = html + " <option>" + countryName + "</option>";
                }
                html = html + "<option disabled class='disabled-options'>Region</option>"; 
                for (String regionName : region) {
                    html = html + " <option>" + regionName + "</option>";
                }
                html = html + "</select>"; 
                html = html + "</div>";

        
                html = html + "   <div class='form-group'>";
                html = html + "      <label for='similarity_drop'>Similarity by:</label>";
                html = html + "      <select id='similarity_drop' name='similarity_drop'>";
                html = html + "<option value=\"\" selected disabled hidden>--Select--</option>";
                        
                html = html + " <option>" + "Food products they have in common" + "</option>";
                html = html + " <option>" + "Overall percentage of food loss/waste" + "</option>";
                html = html + " <option>" + "Both common food products and their loss/waste percentage (for countries only)" + "</option>";
                html = html + "</select>"; 
                html = html + "</div>";

                html = html + "   <div class='form-group'>";
                html = html + "      <label for='similaritybased_drop'>Similarity based on:</label>";
                html = html + "      <select id='similaritybased_drop' name='similaritybased_drop'>";
                html = html + "<option value=\"\" selected disabled hidden>--Select--</option>";
                        
                html = html + " <option>" + "Absolute" + "</option>";
                html = html + " <option>" + "Level of Overlap" + "</option>";
                html = html + "</select>"; 
                html = html + "</div>";

                html = html + "   <div class='form-group'>";
                html = html + "      <label for='number_textbox'>Number of Similar Region/Country</label>";
                html = html + "      <input class='form-control' id='number_textbox' name='number_textbox'>";
                html = html + "   </div>";
        
                html = html + "   <button type='submit' class='btn btn-primary'>Submit</button>";
        
                html = html + "</form>";
        
        
                String year_drop = context.formParam("year_drop");
                String countryregionname_drop = context.formParam("countryregionname_drop");
                String similarity_drop = context.formParam("similarity_drop");
                String similaritybased_drop = context.formParam("similaritybased_drop");
                String number_text = context.formParam("number_textbox");



               
                if (year_drop != null && countryregionname_drop != null && similarity_drop != null && similaritybased_drop != null && (number_text != null && !number_text.trim().isEmpty())){
                    number_text = number_text.trim();
                    try {
                    if (Integer.valueOf(number_text) <= 20 && Integer.valueOf(number_text) >= 0  && !number_text.equals("-0")) {
                    html = html + outputData(year_drop, countryregionname_drop, similarity_drop, similaritybased_drop, number_text);
                    }
                    else {
                    html = html + "<h3>Select an appropriate amount of groups (0 - 20)</h3>";
                    }
                } catch (NumberFormatException e) {
                    html = html + "<h3>Select an appropriate amount of groups (0 - 20)</h3>";
                }
                }
                else {
                    html = html + "<h3>Please fill in all fields</h3>";
                }
        
                // Close Content div
                html = html + "</div>";
        
        
                // Footer
                html = html + """
            <div class='footer'>
                <h2>Links to other pages</h2>
                <a href ='/'>Homepage</a>
                <a href='mission.html'>Our Mission</a>
                <a href='page2A.html'>Country Yearly Comparison</a>
                <a href='page2B.html'>Food Group Yearly Comparison</a>
                <a href='page3B.html'>Food Group Similarity</a>
            </div>
        """;
        
                // Finish the HTML webpage
                html = html + "</body>" + "</html>";
                
        
                // DO NOT MODIFY THIS
                // Makes Javalin render the webpage
                context.html(html);
            }
        
            public String outputData(String year_drop, String countryregionname_drop, String similarity_drop, String similaritybased_drop, String number_text) {
                String html = "<h2> Similarity Analysis </h2>";
            
                ArrayList<String> similarity = getSimilarity(year_drop, countryregionname_drop, similarity_drop, similaritybased_drop, number_text);
                if (similarity_drop.equals("Food products they have in common")){
                    html += "<table><tr>" +
                            "<th>Country/Region</th>" +
                            "<th>Number of Food Products</th>" +
                            "<th>Similarity Score (Most similar to least)</th>" +
                            "<th>Similarity Score Calculation for chosen 'similarity by'(Similar Food Products)</th>";
                    html += "</tr>";
                } 
                else if (similarity_drop.equals("Overall percentage of food loss/waste")){
                    html += "<table><tr>" +
                            "<th>Country/Region</th>" +
                            "<th>Overall Loss Percentage</th>" +
                            "<th>Similarity Score (Most similar to least)</th>" +
                            "<th>Similarity Score Calculation for chosen 'similarity by'(Overall Loss Percentage)</th>";
                    html += "</tr>";
                }
                else if (similarity_drop.equals("Both common food products and their loss/waste percentage (for countries only)")){
                    html += "<table><tr>" +
                            "<th>Country</th>" +
                            "<th>Number of Food Products</th>" +
                            "<th>Overall Loss Percentage</th>" +
                            "<th>Similarity Score (Most similar to least)</th>" +
                            "<th>Similarity Score Calculation for chosen 'similarity by'(Both)</th>";
                    html += "</tr>";
                }
            
                    for (String info : similarity) {
                        html += info;
                    }
            
                    html += "</table>";
            
                return html;            
            }
            
            
        
            public ArrayList<String> getSimilarity(String year_drop, String countryregionname_drop, String similarity_drop, String similaritybased_drop, String number_text) {
                ArrayList<String> sim = new ArrayList<>();
                
                // Setup the variable for the JDBC connection
                Connection connection = null;
                JDBCConnection jdbc = new JDBCConnection();
                ArrayList<String> country = jdbc.getCountryName();
                ArrayList<String> region = jdbc.getRegionName();

                try {
                    // Connect to JDBC database
                    connection = DriverManager.getConnection(JDBCConnection.DATABASE);
                
                    // Prepare a new SQL Query & Set a timeout
                    Statement statement = connection.createStatement();
                    statement.setQueryTimeout(30);
                    String query = "";

                    if (similarity_drop.equals("Food products they have in common")){
                        if (similaritybased_drop.equals("Absolute")){
                            for (String countryName : country) {
                                if (countryName.equals(countryregionname_drop)) {
                                    query += "SELECT Unselected.countryName as countryName, ABS(count2-count1) As sim, count2, count1 From" +
                                            "(SELECT Count(Distinct c.cpcCode) AS count1, c.commodityName " +
                                            "FROM Commodity AS c " +
                                            "JOIN CountryLossData AS cld ON c.cpcCode = cld.cpcCode " +
                                            "JOIN Country co1 ON co1.m49code = cld.m49code " +
                                            "WHERE cld.m49Code = (SELECT cld.m49Code " +
                                            "FROM CountryLossData cld2 " +
                                            "JOIN Country co2 on co2.m49code = cld2.m49code " +
                                            "WHERE countryName = " + "'" + countryregionname_drop + "') " +
                                            "AND cld.year = " + year_drop + " " + 
                                            "GROUP BY c.commodityName) As selectedCountry " +
                                            "JOIN " +
                                            "(SELECT Count(Distinct c.cpcCode) AS count2, c.commodityName, co1.countryName " +
                                            "FROM Commodity AS c " +
                                            "JOIN CountryLossData AS cld ON c.cpcCode = cld.cpcCode " +
                                            "JOIN Country co1 ON co1.m49code = cld.m49code " +
                                            "WHERE cld.m49Code = (SELECT cld.m49Code " +
                                            "FROM CountryLossData cld2 " +
                                            "JOIN Country co2 on co2.m49code = cld2.m49code " +
                                            "WHERE countryName != 'India') " +
                                            "AND cld.year = " + year_drop +
                                            " GROUP BY co1.countryName)" +
                                            "As unselected " +
                                            "ON SelectedCountry.commodityName = Unselected.commodityName " +
                                            "ORDER BY sim ASC " +
                                            "LIMIT " + number_text;
                                }
                                else {
                                    query += "SELECT Unselected.regionName as countryName, ABS(Unselected.count2 - SelectedRegion.count1) AS sim, Unselected.count2 as count2 "+
                                            "FROM(SELECT COUNT(DISTINCT c.cpcCode) AS count1, c.commodityName "+
                                            "FROM Commodity AS c "+
                                            "JOIN RegionLossData AS rld ON c.cpcCode = rld.cpcCode "+
                                            "JOIN Region rg1 ON rg1.m49Code = rld.m49Code "+
                                            "WHERE rg1.regionName = '" + countryregionname_drop + "' AND rld.year = " + year_drop + " "+
                                            "GROUP BY c.commodityName) AS SelectedRegion "+
                                            "RIGHT JOIN(SELECT COUNT(DISTINCT c.cpcCode) AS count2, c.commodityName, rg1.regionName "+
                                            "FROM Commodity AS c "+
                                            "JOIN RegionLossData AS rld ON c.cpcCode = rld.cpcCode "+
                                            "JOIN Region rg1 ON rg1.m49Code = rld.m49Code "+
                                            "WHERE rg1.regionName != '" + countryregionname_drop + "'AND rld.year = " + year_drop + " "+
                                            "GROUP BY c.commodityName, rg1.regionName) AS Unselected "+
                                            "ON SelectedRegion.commodityName = Unselected.commodityName "+
                                            "ORDER BY sim ASC "+
                                            "LIMIT " + number_text + ";";
                                }
                            }
                            
                        }
                        else if (similaritybased_drop.equals("Level of Overlap")) {
                            query += "";
                        }
                    }
                    else if (similarity_drop.equals("Overall percentage of food loss/waste")){
                        if (similaritybased_drop.equals("Absolute")){
                            query += "";
                        }
                        else if (similaritybased_drop.equals("Level of Overlap")) {
                            query += "";
                        }
                    }
                    else if (similarity_drop.equals("Both common food products and their loss/waste percentage (for countries only)")){
                        if (similaritybased_drop.equals("Absolute")){
                            query += "";
                        }
                        else if (similaritybased_drop.equals("Level of Overlap")) {
                            query += "";
                        }
                    }
        
            
                    
                
                    System.out.println("Executing query: " + query);
                
                    // Get Result
                    ResultSet results = statement.executeQuery(query);


                    while (results.next()) {
                        String details = "";
                        if (similarity_drop.equals("Food products they have in common")){
                            String calculationForSim = "<u>How it was calculated:</u><br> Absolute Value of (Country/Region Shown - Country/Region Selected)"; 
                            details = "<tr>" +
                                            "<td>" + results.getString("countryName") + "</td>" +
                                            "<td>" + results.getString("count2") + "</td>" +
                                            "<td>" + results.getString("sim") + "</td>" +
                                            "<td>" + calculationForSim + "</td>";
                        } 
                        else if (similarity_drop.equals("Overall percentage of food loss/waste")){
                            String calculationForSim = "<u>How it was calculated:</u><br> Absolute Value of "; 
                            details = "<tr>" +
                                            "<td>" + results.getString("countryName") + "</td>" +
                                            "<td>" + results.getString("OverallLossPercentage") + "</td>" +
                                            "<td>" + results.getString("similarityScore") + "</td>" +
                                            "<td>" + calculationForSim + "</td>";
                        }
                        else if (similarity_drop.equals("Both common food products and their loss/waste percentage (for countries only)")){
                            String calculationForSim = "<u>How it was calculated:</u><br> Absolute Value of "; 
                            details = "<tr>" +
                                            "<td>" + results.getString("countryName") + "</td>" +
                                            "<td>" + results.getString("common_food_group_count") + "</td>" +
                                            "<td>" + results.getString("OverallLossPercentage") + "</td>" +
                                            "<td>" + results.getString("similarityScore") + "</td>" +
                                            "<td>" + calculationForSim + "</td>";
                        }
                        sim.add(details);
                    }

                    
                
                    
                    // Close the statement because we are done with it
                    statement.close();
                } catch (SQLException e) {
                    // If there is an error, let's just print the error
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
                
                return sim;
            } 
        }


