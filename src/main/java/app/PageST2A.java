package app;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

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

public class PageST2A implements Handler {

    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/page2A.html";

    @Override
    public void handle(Context context) throws Exception {
        // Create a simple HTML webpage in a String
        String html = "<html>";

        // Add some Head information
        html = html + "<head <link rel=\"preconnect\" href=\"https://fonts.googleapis.com\">\r\n" + //
                        "<link rel=\"preconnect\" href=\"https://fonts.gstatic.com\" crossorigin>\r\n" + //
                        "<link href=\"https://fonts.googleapis.com/css2?family=Montserrat:ital,wght@0,100..900;1,100..900&family=Poppins:ital,wght@0,100;0,200;0,300;0,400;0,500;0,600;0,700;0,800;0,900;1,100;1,200;1,300;1,400;1,500;1,600;1,700;1,800;1,900&display=swap\" rel=\"stylesheet\"<link rel=\"preconnect\" href=\"https://fonts.googleapis.com\">\r\n" + //
                        "<link rel=\"preconnect\" href=\"https://fonts.gstatic.com\" crossorigin>\r\n" + //
                        "<link href=\"https://fonts.googleapis.com/css2?family=Montserrat:ital,wght@0,100..900;1,100..900&family=Poppins:ital,wght@0,100;0,200;0,300;0,400;0,500;0,600;0,700;0,800;0,900;1,100;1,200;1,300;1,400;1,500;1,600;1,700;1,800;1,900&display=swap\" rel=\"stylesheet\">" + 
               "<title>Subtask 2.1</title>";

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

        // Add header content block
        // html = html + """
        //     <div class='header'>
        //         <h1>Country Yearly Comparison</h1>
        //     </div>
        // """;

        // Add Div for page Content
        html = html + "<div class='content'>";
        html = html + "<h2>Yearly Analysis by Countries</h2>";
        html = html + "<form action='/page2A.html' method='post'>";

        JDBCConnection jdbc = new JDBCConnection();
        ArrayList<Integer> years = jdbc.getYear();
        ArrayList<String> country = jdbc.getCountryName();

        // Add HTML for the page content
        html = html + "   <div class='form-group'>";
        html = html + "      <label for='startyear_drop'>Select the start year:</label>";
        html = html + "      <select id='startyear_drop' name='startyear_drop'>";
        html = html + "<option value= selected disabled hidden>--Select--</option>";
        
        for (int year : years) {
            html = html + " <option>" + year + "</option>";
        }
        html = html + "      </select>";
        html = html + "   </div>";

        html = html + "   <div class='form-group'>";
        html = html + "      <label for='endyear_drop'>Select the end year:</label>";
        html = html + "      <select id='endyear_drop' name='endyear_drop'>";
        html = html + "<option value= selected disabled hidden>--Select--</option>";
        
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
        html = html + " <option>" + "Supply Stage" + "</option>";
        html = html + " <option>" + "Cause" + "</option>";
        html = html + "</select>"; 
        html = html + "</div>";

        html = html + "   <div class='form-group'>";
        html = html + "      <label for='order_drop'>Select the order:</label>";
        html = html + "      <select id='order_drop' name='order_drop'>";
        html = html + "<option value= selected disabled hidden>--Select--</option>";
            html = html + " <option>" + "Ascending" + "</option>";
            html = html + " <option>" + "Descending" + "</option>";
            html = html + "</select>"; 
        
        html = html + "   </div>";
        html = html + "<div class='button-container'>";
        html = html + "   <button type='submit' class='btn btn-primary'>Submit</button>";
        html = html + "</div>";

        html = html + "</form>";


        String startYear_drop = context.formParam("startyear_drop");
        String endYear_drop = context.formParam("endyear_drop");
        List<String> countryname_drop = context.formParams("countryname_drop");
        List<String> preference = context.formParams("column_drop");
        String order_drop = context.formParam("order_drop");
       
        if (startYear_drop != null && endYear_drop != null && !countryname_drop.isEmpty() && !preference.isEmpty() && order_drop != null) {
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
        html = html + "</div></div>";
        html = html + "</div>";
        // Footer
        html = html + """
            <div class='footer'>
                <h2>Links to other pages</h2>
                <div class="footer-links">
                <a href ='/'>Homepage</a>
                <a href='mission.html'>Our Mission</a>
                <a href='page2B.html'>Food Group Yealy Comparison</a>
                <a href='page3A.html'>Country Similarity</a>
                <a href='page3B.html'>Food Group Similarity</a>
                </div>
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
            html += "<th>Money Difference</th>";
    
            html += "</tr>";
    
            for (String info : lossPercentageDiff) {
                html += info;
            }
    
            html += "</table>";
    
        return html;
    }
    


    public ArrayList<String> getDiff(String start, String end, List<String> countries, List<String> preference, String order) {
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
               "(AVG(COALESCE(cld_end.lossPercentage, 0)) - AVG(COALESCE(cld_start.lossPercentage, 0))) / NULLIF(AVG(COALESCE(cld_start.lossPercentage, 0)), 0) * 100 AS lossChange, " +
               "SUM(COALESCE(cm_end.lossMoneyValues, 0)) AS endmoney, " +
               "SUM(COALESCE(cm_start.lossMoneyValues, 0)) AS startmoney, " +
               "(SUM(COALESCE(cm_end.lossMoneyValues, 0)) - SUM(COALESCE(cm_start.lossMoneyValues, 0))) AS moneyWasted";

                if (preference.contains("Commodity")) {
                    query += ", cm_start.commodityName";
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
                        "LEFT JOIN CountryLossData cld_start ON c.m49Code = cld_start.m49code AND cld_start.year = " + start + " " +
                        "LEFT JOIN CountryLossData cld_end ON c.m49Code = cld_end.m49code AND cld_end.year = " + end + " " +
                        "LEFT JOIN Commodity cm_start ON cld_start.cpcCode = cm_start.cpcCode " +
                        "LEFT JOIN Commodity cm_end ON cld_end.cpcCode = cm_end.cpcCode " +
                        "WHERE c.countryName IN (" + allCountries + ")" + " " +
                        "GROUP BY c.countryName";

                if (preference.contains("Commodity")) {
                    query += ", cm_start.commodityName";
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
                    details += "<td>$" + df.format(results.getDouble("moneyWasted")) + "</td>";

                    details += "</tr>";

                    // Add to appropriate list
                    if (details.contains("N/A")) {
                        naResults.add(details);
                    } else {
                        diff.add(details);
                    }
                }

                // W3SCHOOLS TALK ABOUT THIS: https://www.w3schools.com/sql/ (FOR ALL THE QUERIES)


        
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
