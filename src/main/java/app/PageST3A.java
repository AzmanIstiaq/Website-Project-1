package app;

import java.util.ArrayList;
import java.util.List;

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
                <a href='/'>Homepage</a>
                <a href='mission.html'>Our Mission</a>
                <a href='page2A.html'>Country Yearly Comparison</a>
                <a href='page2B.html'>Food Group Yearly Comparison</a>
                <a href='page3A.html'>Country Similarity</a>
                <a href='page3B.html'>Food Group Similarity</a>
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
                        
                html = html + " <option>" + "Foods products they have in common" + "</option>";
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
                List<String> countryregionname_drop = context.formParams("countryregionname_drop");
                List<String> similarity_drop = context.formParams("similarity_drop");
                List<String> similaritybased_drop = context.formParams("similaritybased_drop");


               
                if (year_drop != null && !similarity_drop.isEmpty() && similaritybased_drop.isEmpty() && !countryregionname_drop.isEmpty()) {
                    if (Integer.valueOf(year_drop) < Integer.valueOf(year_drop)) {
                       html = html + outputData(year_drop, year_drop, countryregionname_drop, similarity_drop);
                    }
                    else {
                     html = html + "<h3><b>Select valid years (make sure end year is bigger than start year)</b></h3>";
                    }
                 }
                 else {
                     html = html + "<h3><b>Please fill in all fields</b></h3>";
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
        
            public String outputData(String start, String end, List<String> countries, List<String> preference) {
                String html = "<h2> Loss Percent Analysis </h2>";
            
                ArrayList<String> lossPercentageDiff = getDiff(start, end, countries, preference);
            
                    html += "<table><tr>" +
                            "<th>Country</th>" +
                            "<th>Start Year</th>" +
                            "<th>Start Loss Percentage</th>" +
                            "<th>End Year</th>" +
                            "<th>End Loss Percentage</th>" +
                            "<th>Loss Change</th>";
        
                    if (preference.contains("Commodity")) {
                        html += "<th>Commodity</th>";
                    }    
                    if (preference.contains("Activity")) {
                        html += "<th>Activity</th>";
                    }
                    if (preference.contains("Supply Stage")) {
                        html += "<th>Supply Stage</th>";
                    }
                    if (preference.contains("Cause")) {
                        html += "<th>Cause</th>";
                    }
            
                    html += "</tr>";
            
                    for (String info : lossPercentageDiff) {
                        html += info;
                    }
            
                    html += "</table>";
            
                return html;
            }
            
        
        
            public ArrayList<String> getDiff(String start, String end, List<String> countries, List<String> preference) {
                ArrayList<String> diff = new ArrayList<>();
                ArrayList<String> naResults = new ArrayList<>();
                
                // Setup the variable for the JDBC connection
                Connection connection = null;
                
                try {
                    // Connect to JDBC database
                    connection = DriverManager.getConnection(JDBCConnection.DATABASE);
                
                    // Prepare a new SQL Query & Set a timeout
                    Statement statement = connection.createStatement();
                    statement.setQueryTimeout(30);
                    
                    // Properly quote the country names to prevent SQL injection
                    String allCountries = "";
                    for (String country : countries) {
                        if (!allCountries.isEmpty()) {
                            allCountries += ", ";
                        }
                        allCountries += "'" + country.replace("'", "''") + "'";
                    }
        
        
            
                    // Construct the base query
                    String query = "SELECT c.countryName, " +
                                           "AVG(COALESCE(cld_start.lossPercentage, 0)) AS avgStartLoss, " +
                                           "AVG(COALESCE(cld_end.lossPercentage, 0)) AS avgEndLoss, " +
                                           "(AVG(COALESCE(cld_end.lossPercentage, 0)) - AVG(COALESCE(cld_start.lossPercentage, 0))) / NULLIF(AVG(COALESCE(cld_start.lossPercentage, 0)), 0) * 100 AS lossChange";
                                        
                                            if (preference.contains("Commodity")) {
                                                query += ", cm.commodityName";
                                        }
                                            if (preference.contains("Activity")) {
                                                query += ", cld_start.activity";
                                        }
                                            if (preference.contains("Supply Stage")) {
                                                query += ", cld_start.stage";
                                        }
                                            if (preference.contains("Cause")) {
                                                query += ", cld_start.cause";
                                        }
        
                    query += " FROM Country c " +
                                "JOIN ConnectedTo AS h ON c.m49Code = h.m49Code " +
                                "JOIN Commodity AS cm ON h.cpcCode = cm.cpcCode " +
                                "LEFT JOIN CountryLossData cld_start ON c.m49Code = cld_start.m49code AND cld_start.year = " + start + " " +
                                "LEFT JOIN CountryLossData cld_end ON c.m49Code = cld_end.m49code AND cld_end.year = " + end + " "+
                                "WHERE c.countryName IN (" + allCountries + ")" + " " +
                                "GROUP BY c.countryName, cm.commodityName, cld_start.activity, cld_start.stage, cld_start.cause";
                
                    
                
                    String finalQuery = query + " ORDER BY lossChange " + (order.equals("Ascending") ? "ASC" : "DESC");
                
                    System.out.println("Executing query: " + finalQuery);
                
                    // Get Result
                    ResultSet results = statement.executeQuery(finalQuery);
                    DecimalFormat df = new DecimalFormat("#.#");
                
                    // Process all of the results
                    while (results.next()) {
                        String details = "<tr>" +
                                         "<td>" + results.getString("countryName") + "</td>" +
                                         "<td>" + start + "</td>" +
                                         "<td>" + (results.getString("avgStartLoss") == null || results.getString("avgStartLoss").equals("0.0") ? "No data for " + start : (df.format(Double.parseDouble(results.getString("avgStartLoss"))) + "%")) + "</td>" +
                                         "<td>" + end + "</td>" +
                                         "<td>" + (results.getString("avgEndLoss") == null || results.getString("avgEndLoss").equals("0.0") ? "No data for " + end : (df.format(Double.parseDouble(results.getString("avgEndLoss"))) + "%")) + "</td>" +
                                         "<td>" + (results.getString("avgStartLoss").equals("0.0") || results.getString("avgEndLoss").equals("0.0") ? "N/A" : (df.format(results.getDouble("lossChange")) + "%")) + "</td>";
                
                        if (preference.contains("Commodity")) {
                            details += "<td>" + (results.getString("commodityName") == null || results.getString("commodityName").equals("") ? "No Commodity" : results.getString("commodityName")) + "</td>";
                        }
                        if (preference.contains("Activity")) {
                            details += "<td>" + (results.getString("activity") == null || results.getString("activity").equals("") ? "No activity" : results.getString("activity")) + "</td>";
                        }
                        if (preference.contains("Supply Stage")) {
                            details += "<td>" + (results.getString("stage") == null || results.getString("stage").equals("") ? "No Stage" : results.getString("stage")) + "</td>";
                        }
                        if (preference.contains("Cause")) {
                            details += "<td>" + (results.getString("cause") == null || results.getString("cause").equals("") ? "No Cause" : results.getString("cause")) + "</td>";
                        }
                
                        details += "</tr>";
                        
                        // Add to appropriate list
                        if (details.contains("N/A")) {
                            naResults.add(details);
                        } else {
                            diff.add(details);
                        }
                    }
                
                    // Add N/A results at the end
                    diff.addAll(naResults);
                    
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
                
                return diff;
            } 
        }


