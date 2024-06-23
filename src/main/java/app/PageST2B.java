package app;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.HashSet;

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
        html = html + "<head <head <link rel=\"preconnect\" href=\"https://fonts.googleapis.com\">\r\n" + //
                        "<link rel=\"preconnect\" href=\"https://fonts.gstatic.com\" crossorigin>\r\n" + //
                        "<link href=\"https://fonts.googleapis.com/css2?family=Montserrat:ital,wght@0,100..900;1,100..900&family=Poppins:ital,wght@0,100;0,200;0,300;0,400;0,500;0,600;0,700;0,800;0,900;1,100;1,200;1,300;1,400;1,500;1,600;1,700;1,800;1,900&display=swap\" rel=\"stylesheet\"<link rel=\"preconnect\" href=\"https://fonts.googleapis.com\">\r\n" + //
                        "<link rel=\"preconnect\" href=\"https://fonts.gstatic.com\" crossorigin>\r\n" + //
                        "<link href=\"https://fonts.googleapis.com/css2?family=Montserrat:ital,wght@0,100..900;1,100..900&family=Poppins:ital,wght@0,100;0,200;0,300;0,400;0,500;0,600;0,700;0,800;0,900;1,100;1,200;1,300;1,400;1,500;1,600;1,700;1,800;1,900&display=swap\" rel=\"stylesheet\">" + 
               "<title>Subtask 2.2</title>";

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
        //         <h1>Food Group Yearly Comparison</h1>
        //     </div>
        // """;
        JDBCConnection jdbc = new JDBCConnection();
        ArrayList<Integer> years = jdbc.getYear();
        ArrayList<String> group = jdbc.getFoodGroup();

        // Add Div for page Content
        html = html + "<div class='content'>";
        html = html + "<h2>Yearly Comparison by Food Groups</h2>";
        html = html + "<form action='/page2B.html' method='post'>";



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
        html = html + "      <label for='foodgroup_drop'>Select your Food Group:</label>";
        html = html + "      <select id='foodgroup_drop' name='foodgroup_drop' multiple>";
                
        for (String foodGroup1 : group) {
            html = html + " <option>" + foodGroup1 + "</option>";
        }
        html = html + "</select>"; 
        html = html + "</div>";

        html = html + "   <div class='form-group'>";
        html = html + "      <label for='column_drop'>Select which column(s) to add:</label>";
        html = html + "      <select id='column_drop' name='column_drop' multiple>";
                
            html = html + " <option>" + "Activity" + "</option>";
            html = html + " <option>" + "Stage" + "</option>";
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
        List<String> foodGroup_drop = context.formParams("foodgroup_drop");
        List<String> preference = context.formParams("column_drop");
        String order_drop = context.formParam("order_drop");

        if (startYear_drop != null && endYear_drop != null && !foodGroup_drop.isEmpty() && !preference.isEmpty() && order_drop != null) {
           if (Integer.valueOf(startYear_drop) < Integer.valueOf(endYear_drop)) {
              html = html + outputData(startYear_drop, endYear_drop, foodGroup_drop, preference, order_drop);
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
        html = html + "</div'>";


        // Footer
        html = html + """
            <div class='footer'>
                <h2>Links to other pages</h2>
                <div class="footer-links">
                <a href ='/'>Homepage</a>
                <a href='mission.html'>Our Mission</a>
                <a href='page2A.html'>Country Yearly Comparison</a>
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


    public String outputData (String start, String end, List<String> group, List<String> preference, String order) {
        String html = "";
        html = html + "<h2> Loss Percent Analysis </h2>";

        ArrayList<String> lossPercentageDiff = getDiff(start, end, group, preference, order);

        if(lossPercentageDiff.isEmpty()) {
            html = html + "<h3> <b>No data is available for your selections or you haven't selected all fields<b></h3>";
        }
        else {

        html = html + "<table><tr>" +
        "<th>Food group</th>";
        for (String selected : preference) {
            html = html + "<th>" + selected + "</th>";
        }
        html = html +"<th>Loss difference</th>";
        html = html + "<th>Money Difference</th></tr>";

        Set<String> data = new HashSet<>();

        for (String info : lossPercentageDiff) {
            if (!data.contains(info)) {
               html = html + info;
               data.add(info);
        }
    }
        html = html + "</table>";
    }  

        return html;
    }


    public ArrayList<String> getDiff(String start, String end, List<String> foodGroup, List<String> preference, String order) {
        ArrayList<String> diff = new ArrayList<String>();

        // Setup the variable for the JDBC connection
        Connection connection = null;

        try {
            // Connect to JDBC data base
            connection = DriverManager.getConnection(JDBCConnection.DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);
            // The Query
            if (order.equals("Ascending")) {
            for (String group : foodGroup) {
            String query = "SELECT" + " start.foodgroupName";
            
            for (String selected : preference) {
                query = query + ", start." + selected;
            }

            query = query + " , ((ends.endaverageloss - start.startaverageloss)/start.startaverageloss * 100) AS loss, (ends.endmoney - start.startmoney) AS moneyWasted FROM (";
            
            query = query + "SELECT DISTINCT foodgroupname, ";
            for (String selected : preference) {
                query = query + selected + ", ";
            }
            query = query + "AVG(lossPercentage) AS startaverageloss, SUM(lossMoneyValues) AS startmoney FROM foodgroup AS f " +
            " JOIN FOODLOSSDATA AS f1 ON f.foodgroupcpc = f1.cpcCodeFoodGroup " +
            " JOIN commodity AS c ON f1.cpcCodefoodgroup = c.foodgroupcode " +
            " WHERE f1.YEAR = " + start + " AND foodgroupname IN (";

            for (int i = 0; i < foodGroup.size(); ++i) {
                query = query + "'" + foodGroup.get(i) + "'";
                if (i < foodGroup.size() - 1) {
                   query = query + ",";
                }
               }
            query = query + ") GROUP BY foodgroupname";
           
            // " AND foodgroupname = '" + group + "'" +
            for (String selected : preference) {
                query = query + " , " + selected;
            }
            
            query = query + ") AS start JOIN (";
            
            query = query + "SELECT DISTINCT foodgroupname";

            for (String selected : preference) {
                query = query + " , " + selected;
            }

            query = query + ", AVG(lossPercentage) AS endaverageloss, SUM(lossMoneyValues) AS endmoney FROM foodgroup AS f " +
            "JOIN FOODLOSSDATA AS f1 ON f.foodgroupcpc = f1.cpcCodeFoodGroup " +
            " JOIN commodity AS c ON f1.cpcCodefoodgroup = c.foodgroupcode " +
            " WHERE f1.YEAR = " + end + " AND foodgroupname IN (";

            for (int i = 0; i < foodGroup.size(); ++i) {
                 query = query + "'" + foodGroup.get(i) + "'";
                 if (i < foodGroup.size() - 1) {
                    query = query + ",";
                 }
                }
            query = query + ") GROUP BY foodgroupname";

            
            for (String selected : preference) {
                query = query + ", " + selected;
            }
            query = query + ") AS ends " +
            "ON start.foodgroupname = ends.foodgroupname" + 
            " ORDER BY loss ASC";
            



        
            System.out.println(query);

            // Get Result
            ResultSet results = statement.executeQuery(query);

            
            Set<String> fullGroups = new HashSet<>();

            // Process all of the results
            while (results.next()) {
                String groupName = results.getString("foodGroupName");
                fullGroups.add(groupName);
                String details = "<tr>" +
                "<td>" + groupName + "</td>";
                for (String selected : preference) {
                    String selected1 = results.getString(selected);
                    if (selected1.equals("")) {
                        selected1 = "No " + selected;
                    }
                    details = details + "<td>" + selected1 + "</td>";
                }
                details = details + "<td>" + Math.round(results.getDouble("loss"))  + "%</td>";
                details = details + "<td>$" + (Math.round(results.getDouble("moneyWasted"))) + "</td></tr>";

                diff.add(details);
                }

                            
                for (String group2 : foodGroup) {
                    if (!fullGroups.contains(group2)) {
                    String details1 = "<tr><td>" + group2 + "</td>";
                    int i;
                    for (i = 0; i < preference.size(); ++i) {
                    details1 = details1 + "<td> N/A </td>";
                    }

                    details1 = details1 + "<td> N/A </td>";
                    details1 = details1 + "<td> N/A </td>";
                    diff.add(details1);
                }
            }
                
            
            }   
                
            }
            else if (order.equals("Descending")) {
                for (String group : foodGroup) {
                    String query = "SELECT" + " start.foodgroupName";
        
                    for (String selected : preference) {
                        query = query + ", start." + selected;
                    }
        
                    query = query + " , ((ends.endaverageloss - start.startaverageloss)/start.startaverageloss * 100) AS loss, (ends.endmoney - start.startmoney) AS moneyWasted FROM (";
                    
                    query = query + "SELECT DISTINCT foodgroupname, ";
                    for (String selected : preference) {
                        query = query + selected + ", ";
                    }
                    query = query + "AVG(lossPercentage) AS startaverageloss, SUM(lossMoneyValues) AS startmoney FROM foodgroup AS f " +
                    " JOIN FOODLOSSDATA AS f1 ON f.foodgroupcpc = f1.cpcCodeFoodGroup " +
                    " JOIN commodity AS c ON f1.cpcCodefoodgroup = c.foodgroupcode " +
                    " WHERE f1.YEAR = " + start + " AND foodgroupname IN (";

            for (int i = 0; i < foodGroup.size(); ++i) {
                 query = query + "'" + foodGroup.get(i) + "'";
                 if (i < foodGroup.size() - 1) {
                    query = query + ",";
                 }
                }
            query = query + ") GROUP BY foodgroupname";
                   
                    // " AND foodgroupname = '" + group + "'" +
                    for (String selected : preference) {
                        query = query + " , " + selected;
                    }
                    
                    query = query + ") AS start JOIN (";
                    
                    query = query + "SELECT DISTINCT foodgroupname";
        
                    for (String selected : preference) {
                        query = query + " , " + selected;
                    }
        
                    query = query + ", AVG(lossPercentage) AS endaverageloss, SUM(lossMoneyValues) AS endmoney FROM foodgroup AS f " +
                    "JOIN FOODLOSSDATA AS f1 ON f.foodgroupcpc = f1.cpcCodeFoodGroup " +
                    " JOIN commodity AS c ON f1.cpcCodefoodgroup = c.foodgroupcode " +
                    " WHERE f1.YEAR = " + end + " AND foodgroupname IN (";

            for (int i = 0; i < foodGroup.size(); ++i) {
                 query = query + "'" + foodGroup.get(i) + "'";
                 if (i < foodGroup.size() - 1) {
                    query = query + ",";
                 }
                }
            query = query + ") GROUP BY foodgroupname";
        
                    // " AND foodgroupname = '" + group  + "'" +
                    for (String selected : preference) {
                        query = query + ", " + selected;
                    }
                    query = query + ") AS ends " +
                    "ON start.foodgroupname = ends.foodgroupname" + 
                    " ORDER BY loss DESC";
        
        
        
                
                    System.out.println(query);
        
                    // Get Result
                    ResultSet results = statement.executeQuery(query);
        
                    
                    Set<String> fullGroups = new HashSet<>();
        
                    // Process all of the results
                    while (results.next()) {
                        
                        String groupName = results.getString("foodGroupName");
                        fullGroups.add(groupName);
                        String details = "<tr>" +
                        "<td>" + groupName + "</td>";
                        for (String selected : preference) {
                            String selected1 = results.getString(selected);
                            if (selected1.equals("")) {
                                selected1 = "No " + selected;
                            }
                            details = details + "<td>" + selected1 + "</td>";
                        }
                        details = details + "<td>" + Math.round(results.getDouble("loss"))  + "%</td>";
                        details = details + "<td>$" + (Math.round(results.getDouble("moneyWasted"))) + "</td></tr>";
        
                    diff.add(details);
                        }
        
                        
                        for (String group2 : foodGroup) {
                            if (!fullGroups.contains(group2)) {
                            String details1 = "<tr><td>" + group2 + "</td>";
                            int i;
                            for (i = 0; i < preference.size(); ++i) {
                            details1 = details1 + "<td> N/A </td>";
                            }

                            details1 = details1 + "<td> N/A </td>";
                            details1 = details1 + "<td> N/A </td>";
                            diff.add(details1);
                        }
                    }
            
                        }
            }

            // W3SCHOOLS TALK ABOUT THIS: https://www.w3schools.com/sql/ (FOR ALL THE QUERIES)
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
       
        return diff;
    }
}

