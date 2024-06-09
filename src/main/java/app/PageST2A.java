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

public class PageST2A implements Handler {

    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/page2A.html";

    @Override
    public void handle(Context context) throws Exception {
        // Create a simple HTML webpage in a String
        String html = "<html>";

        // Add some Head information
        html = html + "<head>" + 
               "<title>Subtask 2.1</title>";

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
                <h1>Subtask 2.A</h1>
            </div>
        """;

        // Add Div for page Content
        html = html + "<div class='content'>";
        html = html + "<h2>Yearly comparison by Countries</h2>";
        html = html + "<form action='/page2A.html' method='post'>";

        JDBCConnection jdbc = new JDBCConnection();
        ArrayList<Integer> years = jdbc.getYear();
        ArrayList<String> country = jdbc.getCountryName();

        // Add HTML for the page content
        html = html + "   <div class='form-group'>";
        html = html + "      <label for='startyear_drop'>Select the start year:</label>";
        html = html + "      <select id='startyear_drop' name='startyear_drop'>";
        
        for (int year : years) {
            html = html + " <option>" + year + "</option>";
        }
        html = html + "      </select>";
        html = html + "   </div>";

        html = html + "   <div class='form-group'>";
        html = html + "      <label for='endyear_drop'>Select the end year:</label>";
        html = html + "      <select id='endyear_drop' name='endyear_drop'>";
        
        for (int year : years) {
            html = html + " <option>" + year + "</option>";
        }
        html = html + "      </select>"; 
        html = html + "   </div>";

        html = html + "   <div class='form-group'>";
        html = html + "      <label for='countryname_drop'>Select Country:</label>";
        html = html + "      <select id='countryname_drop' name='countryname_drop' multiple>";
                
        for (String countryName : country) {
            html = html + " <option>" + countryName + "</option>";
        }
        html = html + "</select>"; 
        html = html + "</div>";

        html = html + "   <div class='form-group'>";
        html = html + "      <label for='column_drop'>Select which column(s) to show:</label>";
        html = html + "      <select id='column_drop' name='column_drop' multiple>";
                
        html = html + " <option>" + "Commodity" + "</option>";
        html = html + " <option>" + "Activity" + "</option>";
        html = html + " <option>" + "Food Supply Stage" + "</option>";
        html = html + " <option>" + "Cause of Loss" + "</option>";
        html = html + "</select>"; 
        html = html + "</div>";

        html = html + "   <div class='form-group'>";
        html = html + "      <label for='order_drop'>Select the order:</label>";
        html = html + "      <select id='order_drop' name='order_drop'>";
            html = html + " <option>" + "Ascending" + "</option>";
            html = html + " <option>" + "Descending" + "</option>";
            html = html + "</select>"; 
        
        html = html + "   </div>";

        html = html + "   <button type='submit' class='btn btn-primary'>Submit</button>";

        html = html + "</form>";


        String startYear_drop = context.formParam("startyear_drop");
        String endYear_drop = context.formParam("endyear_drop");
        List<String> countryname_drop = context.formParams("countryname_drop");
        List<String> preference = context.formParams("column_drop");
        String order_drop = context.formParam("order_drop");
       
        if (startYear_drop != null && endYear_drop != null && !countryname_drop.isEmpty() && !preference.isEmpty()) {
            if (Integer.valueOf(startYear_drop) < Integer.valueOf(endYear_drop)) {
               html = html + outputData(startYear_drop, endYear_drop, countryname_drop, preference, order_drop);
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
                <p>COSC2803 - Studio Project Starter Code (Apr24)</p>
            </div>
        """;

        // Finish the HTML webpage
        html = html + "</body>" + "</html>";
        

        // DO NOT MODIFY THIS
        // Makes Javalin render the webpage
        context.html(html);
    }

    public String outputData(String start, String end, List<String> countries, List<String> preference, String order) {
        String html = "<h2> Loss Percent Analysis </h2>";
    
        ArrayList<String> lossPercentageDiff = getDiff(start, end, countries, preference, order);
    
        if (lossPercentageDiff.isEmpty()) {
            html += "<h3><b>No data is available for your selections or you haven't selected all fields</b></h3>";
        } else {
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
            if (preference.contains("Food Supply Stage")) {
                html += "<th>Supply Stage</th>";
            }
            if (preference.contains("Cause of Loss")) {
                html += "<th>Cause of Loss</th>";
            }
    
            html += "</tr>";
    
            for (String info : lossPercentageDiff) {
                html += info;
            }
    
            html += "</table>";
        }
    
        return html;
    }
    


    public ArrayList<String> getDiff(String start, String end, List<String> foodGroup, List<String> preference, String order) {
        ArrayList<String> diff = new ArrayList<>();
    
        // Setup the variable for the JDBC connection
        Connection connection = null;
    
        try {
            // Connect to JDBC data base
            connection = DriverManager.getConnection(JDBCConnection.DATABASE);
    
            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);
    
            for (String group : foodGroup) {
                // Properly quote the food group name to prevent SQL injection
                String quotedGroup = group.replace("'", "''");
    
                // Construct the base query
                String query = "SELECT c.countryName, AVG(IFNULL(cld_start.lossPercentage, 0)) AS avgStartLoss, AVG(IFNULL(cld_end.lossPercentage, 0)) AS avgEndLoss, " +
                               "(AVG(IFNULL(cld_end.lossPercentage, 0)) - AVG(IFNULL(cld_start.lossPercentage, 0))) AS lossChange";
    
                if (preference.contains("Commodity")) {
                    query += ", cm.commodityName";
                }
                if (preference.contains("Activity")) {
                    query += ", IFNULL(cld_start.activity, 'No Activity') AS activity";
                }
                if (preference.contains("Supply Stage")) {
                    query += ", IFNULL(cld_start.supplyStage, 'No data') AS supplyStage";
                }
                if (preference.contains("Cause of Loss")) {
                    query += ", IFNULL(cld_start.causeOfLoss, 'No data') AS causeOfLoss";
                }
    
                query += " FROM Country c " +
                         "JOIN Has h ON c.m49Code = h.m49Code " +
                         "JOIN Commodity cm ON h.cpcCode = cm.cpcCode " +
                         "LEFT JOIN CountryLossData cld_start ON c.m49Code = cld_start.m49code AND cld_start.year = " + start + " " +
                         "LEFT JOIN CountryLossData cld_end ON c.m49Code = cld_end.m49code AND cld_end.year = " + end + " " +
                         "WHERE cm.commodityName = '" + quotedGroup + "' " +
                         "GROUP BY c.countryName";
    
                if (preference.contains("Commodity")) {
                    query += ", cm.commodityName";
                }
                if (preference.contains("Activity")) {
                    query += ", cld_start.activity";
                }
                if (preference.contains("Supply Stage")) {
                    query += ", cld_start.supplyStage";
                }
                if (preference.contains("Cause of Loss")) {
                    query += ", cld_start.causeOfLoss";
                }
    
                query += " ORDER BY lossChange " + (order.equalsIgnoreCase("Descending") ? "DESC" : "ASC");
    
                System.out.println("Executing query: " + query);
    
                // Get Result
                ResultSet results = statement.executeQuery(query);
    
                boolean hasInfo = false;
    
                // Process all of the results
                while (results.next()) {
                    hasInfo = true;
                    String details = "<tr>" +
                                     "<td>" + results.getString("countryName") + "</td>" +
                                     "<td>" + (results.getString("avgStartLoss") == null ? "No data for " + start : results.getString("avgStartLoss")) + "</td>" +
                                     "<td>" + (results.getString("avgEndLoss") == null ? "No data for " + end : results.getString("avgEndLoss")) + "</td>" +
                                     "<td>" + (results.getString("avgStartLoss") == null || results.getString("avgEndLoss") == null ? "N/A" : results.getDouble("lossChange")) + "</td>";
    
                    if (preference.contains("Commodity")) {
                        details += "<td>" + (results.getString("commodityName") == null ? "No Commodity" : results.getString("commodityName")) + "</td>";
                    }
                    if (preference.contains("Activity")) {
                        details += "<td>" + (results.getString("activity") == null ? "No Activity" : results.getString("activity")) + "</td>";
                    }
                    if (preference.contains("Supply Stage")) {
                        details += "<td>" + (results.getString("supplyStage") == null ? "No data" : results.getString("supplyStage")) + "</td>";
                    }
                    if (preference.contains("Cause of Loss")) {
                        details += "<td>" + (results.getString("causeOfLoss") == null ? "No data" : results.getString("causeOfLoss")) + "</td>";
                    }
    
                    details += "</tr>";
                    diff.add(details);
                }
    
                if (hasInfo) {
                    String details1 = "<tr><td>No data is available for " + group;
                            diff.add(details1);
                }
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
    
        return diff;
    }
}
