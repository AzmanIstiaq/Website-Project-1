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
        html = html + "<h2>Comparison by Year</h2>";
        html = html + "<form action='/page2B.html' method='post'>";



        // Add HTML for the page content
        html = html + "   <div class='form-group'>";
        html = html + "      <label for='startyear_drop'>Select the start year:</label>";
        html = html + "      <select id='startyear_drop' name='startyear_drop'>";
        
        JDBCConnection jdbc = new JDBCConnection();
        ArrayList<Integer> years = jdbc.getYear();
        ArrayList<String> group = jdbc.getFoodGroup();
        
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
            html = html + " <option>" + "Ascending" + "</option>";
            html = html + " <option>" + "Descending" + "</option>";
            html = html + "</select>"; 
        
        html = html + "   </div>";

        html = html + "   <button type='submit' class='btn btn-primary'>Submit</button>";

        html = html + "</form>";


        String startYear_drop = context.formParam("startyear_drop");
        String endYear_drop = context.formParam("endyear_drop");
        List<String> foodGroup_drop = context.formParams("foodgroup_drop");
        List<String> preference = context.formParams("column_drop");
        // if (startYear_drop == null || endYear_drop == null || activity_drop == null ||
        // causeOfLoss_drop == null || foodGroup_drop == null || stage_drop == null ) {
        //     html = html + "<h2><i>No Results to show for dropbox</i></h2>";
        // }
        // else {
            html = html + outputData(startYear_drop, endYear_drop, foodGroup_drop, preference);
            // , activity_drop, foodGroup_drop, causeOfLoss_drop, stage_drop
        // }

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


    public String outputData (String start, String end, List<String> group, List<String> preference) {
        String html = "";
        html = html + "<h2> Loss Percent values </h2>";

        ArrayList<String> lossPercentageDiff = getDiff(start, end, group, preference);

        if(lossPercentageDiff.isEmpty()) {
            html = html + "<p> No data is available </p>";
        }
        else {

        html = html + "<table><tr>" +
        "<th>Food group</th>";
        for (String selected : preference) {
            html = html + "<th>" + selected + "</th>";
        }
        html = html +"<th>Loss difference</th></tr>";

        for (String info : lossPercentageDiff) {
            html = html + info;
        }

        html = html + "</table>";
    }  

        return html;
    }


    public ArrayList<String> getDiff(String start, String end, List<String> foodGroup, List<String> preference) {
        ArrayList<String> diff = new ArrayList<String>();

        // Setup the variable for the JDBC connection
        Connection connection = null;

        try {
            // Connect to JDBC data base
            connection = DriverManager.getConnection(JDBCConnection.DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);
            int i;
            // The Query
            for (i = 0; i < foodGroup.size(); ++i) {
            String query = "SELECT" + " start.commodityName";

            for (String selected : preference) {
                query = query + ", start." + selected;
            }

            query = query + " , ((ends.endaverageloss - start.startaverageloss)/start.startaverageloss * 100) AS loss FROM (";
            
            query = query + "SELECT DISTINCT commodityName, ";
            for (String selected : preference) {
                query = query + selected + ", ";
            }
            query = query + "AVG(lossPercentage) AS startaverageloss FROM commodity AS c " +
            " JOIN FOODLOSSDATA AS f ON c.cpcCode = f.cpcCodeFoodGroup " +
            " WHERE f.YEAR = " + start + " AND commodityName = '" + foodGroup.get(i) + "'" +
            " GROUP BY commodityName";
            for (String selected : preference) {
                query = query + " , " + selected;
            }
            
            query = query + ") AS start JOIN (";
            
            query = query + "SELECT DISTINCT commodityName";

            for (String selected : preference) {
                query = query + " , " + selected;
            }

            query = query + ", AVG(lossPercentage) AS endaverageloss FROM commodity AS c " +
            "JOIN FOODLOSSDATA AS f ON c.cpcCode = f.cpcCodeFoodGroup " +
            " WHERE YEAR = " + end + " AND commodityName = '" + foodGroup.get(i) + "'" +
            " GROUP BY commodityName";
            for (String selected : preference) {
                query = query + ", " + selected;
            }
            query = query + ") AS ends " +
            "ON start.commodityName = ends.commodityName" +
            " ORDER BY loss DESC;";
       
        
            System.out.println(query);

            // Get Result
            ResultSet results = statement.executeQuery(query);

            // Process all of the results
            while (results.next()) {
                String details = "<tr>" +
                "<td>" + results.getString("commodityName") + "</td>";
                for (String selected : preference) {
                    String selected1 = results.getString(selected);
                    if (selected1.equals("")) {
                        selected1 = "No " + selected;
                    }
                    details = details + "<td>" + selected1 + "</td>";
                }
                details = details + "<td>" + Math.round(results.getDouble("loss"))  + "%</td> </tr>"
                
                ;

            // if (activity.equals("")){
            //     activity = "No activity";

            // }
            // if (causeOfLoss.equals("")){
            //     causeOfLoss = "No cause";
            // }
            // if (stage.equals("")){
            //     stage = "No stage";
            // }

            

            // String details = "<tr>" + 
            // "<td>" + group + "</td>" +
            // "<td>" + activity + "</td>" +
            // "<td>" + causeOfLoss + "</td>" +
            // "<td>" + stage + "</td>" +
            // "<td>" + lossPerc + "</td> </tr>";

            diff.add(details);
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
       
        return diff;
    }
}


//         // Close Content div
//         html = html + "</div>";

//         // Footer
//         html = html + """
//             <div class='footer'>
//                 <p>COSC2803 - Studio Project Starter Code (Apr24)</p>
//             </div>
//         """;

//         // Finish the HTML webpage
//         html = html + "</body>" + "</html>";
        

//         // DO NOT MODIFY THIS
//         // Makes Javalin render the webpage
//         context.html(html);
//     }

// }
