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
        
        JDBCConnection jdbc = new JDBCConnection();
        ArrayList<Integer> years = jdbc.getYear();;
        ArrayList<String> activity = jdbc.getActivity();
        ArrayList<String> cause = jdbc.getCause();
        ArrayList<String> group = jdbc.getFoodGroup();
        ArrayList<String> stage = jdbc.getStage();

        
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
        
        // html = html + "   <div class='form-group'>";
        // html = html + "      <label for='activity_drop'>Activity:</label>";
        // html = html + "      <select id='activity_drop' name='activity_drop' multiple>";
       

        
        // for (String activities : activity) {
        //     html = html + " <option>" + activities + "</option>";
        // }
        // html = html + "      </select>";
        // html = html + "   </div>";

        // html = html + "   <div class='form-group'>";
        // html = html + "      <label for='supplystage_drop'>Supply stage:</label>";
        // html = html + "      <select id='supplystage_drop' name='supplystage_drop' multiple>";
        
        
        // for (String stages : stage) {
        //     html = html + " <option>" + stages + "</option>";
        // }
        // html = html + "      </select>"; 
        // html = html + "   </div>";

        // html = html + "   <div class='form-group'>";
        // html = html + "      <label for='causeofloss_drop'>Cause of loss:</label>";
        // html = html + "      <select id='causeofloss_drop' name='causeofloss_drop' multiple>";
        
        

        // for (String causes : cause) {
        //     html = html + " <option>" + causes + "</option>";
        // }
        // html = html + "      </select>"; 
        html = html + "   </div>";

        html = html + "   <button type='submit' class='btn btn-primary'>Submit</button>";

        html = html + "</form>";


        String startYear_drop = context.formParam("startyear_drop");
        String endYear_drop = context.formParam("endyear_drop");
        // String activity_drop = context.formParam("activity_drop");
        // String causeOfLoss_drop = context.formParam("causeofloss_drop");
        // String stage_drop = context.formParam("supplystage_drop");
        String foodGroup_drop = context.formParam("foodgroup_drop");
        // if (startYear_drop == null || endYear_drop == null || activity_drop == null ||
        // causeOfLoss_drop == null || foodGroup_drop == null || stage_drop == null ) {
        //     html = html + "<h2><i>No Results to show for dropbox</i></h2>";
        // }
        // else {
            html = html + outputData(startYear_drop, endYear_drop, foodGroup_drop);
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
    
    public ArrayList<String> getStage() {
        ArrayList<String> stage = new ArrayList<String>();

        // Setup the variable for the JDBC connection
        Connection connection = null;

        try {
            // Connect to JDBC data base
            connection = DriverManager.getConnection(JDBCConnection.DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            // The Query
            String query = "SELECT DISTINCT stage FROM foodlossdata WHERE stage != '';";

            System.out.println(query);

            // Get Result
            ResultSet results = statement.executeQuery(query);

            // Process all of the results
            while (results.next()) {
                String name = results.getString("stage");

                stage.add(name);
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
        return stage;
    }

    public ArrayList<String> getCause() {
        ArrayList<String> cause = new ArrayList<String>();

        // Setup the variable for the JDBC connection
        Connection connection = null;

        try {
            // Connect to JDBC data base
            connection = DriverManager.getConnection(JDBCConnection.DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            // The Query
            String query = "SELECT DISTINCT causeOfLoss FROM foodlossdata WHERE causeOfLoss != '';";

            System.out.println(query);

            // Get Result
            ResultSet results = statement.executeQuery(query);

            // Process all of the results
            while (results.next()) {
                String name = results.getString("causeOfLoss");

                cause.add(name);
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
        return cause;
    }

    public String outputData (String start, String end, String group) {
        String html = "";
        html = html + "<h2> Loss Percent values </h2>";

        ArrayList<String> lossPercentageDiff = getDiff(start, end, group);

        if(lossPercentageDiff.isEmpty()) {
            html = html + "<p> No data is available </p>";
        }
        else {
        for (String info : lossPercentageDiff) {
            html = html + "<p>" + info + "</p>";
        }
    }

        return html;
    }


    public ArrayList<String> getDiff(String start, String end, String foodGroup) {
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
            String query = "SELECT" +
            " start.commodityName, start.activityName, start.stage, start.causeOfLoss, ((ends.endaverageloss - start.startaverageloss)/start.startaverageloss * 100) AS loss" +
            " FROM " +
            " (SELECT DISTINCT commodityName, activityName, causeOfLoss, stage, AVG(lossPercentage) AS startaverageloss FROM commodity AS c " +
            " JOIN FOODLOSSDATA AS f ON c.cpcCode = f.cpcCodeFoodGroup " +
            " WHERE f.YEAR = " + start + " AND commodityName = '" + foodGroup + "'" +
            // +
            // " AND (" + activity + " = ' ' OR f.activityName = '" + activity + "' ) " +
            // " AND (" + causeOfLoss + " = ' ' OR f.causeofloss = '" + causeOfLoss + "' ) " +
            // " AND (" + stage + " = ' ' OR f.stage = '" + stage + "') " +
            " GROUP BY commodityName, activityName, causeOfLoss, stage) AS start " +   
            
            " JOIN " +
            
            "(SELECT DISTINCT commodityName, activityName, causeOfLoss, stage, AVG(lossPercentage) AS endaverageloss FROM commodity AS c " +
            "JOIN FOODLOSSDATA AS f ON c.cpcCode = f.cpcCodeFoodGroup " +
            " WHERE YEAR = " + end + " AND commodityName = '" + foodGroup + "'" +
            // +
            // " AND (" + activity + " = ' ' OR activityName = '" + activity + "' ) AND (" + causeOfLoss + " = ' ' OR causeofloss = '" + causeOfLoss + "' ) AND " +
            // "(" + stage + " = ' ' OR stage = '" + stage + "') " +
            " GROUP BY commodityName, activityName, causeOfLoss, stage) AS ends " +
            " ON start.commodityName = ends.commodityName;";
        //     String query = "SELECT " +
        //     "commodityName, activityName, stage, causeOfLoss, " + 
        //     "((SUM(CASE WHEN year = " + end + " THEN lossPercentage ELSE 0 END) - " +
        //      "SUM(CASE WHEN year = " + start + " THEN lossPercentage ELSE 0 END)) / " +
        //     " SUM(CASE WHEN year = " + start + " THEN lossPercentage ELSE 0 END)) * 100 " +
        //     "AS lossPercent FROM " +
        //     "FoodLossData AS f " +
        //     " JOIN commodity AS c ON f.cpcCodeFoodGroup = c.cpcCode " +
        //     " WHERE " +
        //     "year >=" + start + " AND year <= " + end +
        //     " AND (f.activityName = '" + activity + "' OR f.activityName = ' ') " +
        //     " AND (f.stage = '" + stage + "' OR f.stage = ' ') AND (f.causeOfLoss = '" + causeOfLoss + "' OR f.causeOfLoss = ' ') " +
        // " GROUP BY " +
        // "c.commodityName, f.activityName, f.stage, f.causeOfLoss; ";
        
            System.out.println(query);

            // Get Result
            ResultSet results = statement.executeQuery(query);

            // Process all of the results
            while (results.next()) {

                String group = results.getString("commodityName");
                String activity = results.getString("activityName");
                String stage = results.getString("stage");
                String causeOfLoss = results.getString("causeOfLoss");
                double lossPerc = results.getDouble("loss");

            if(!group.equals("") && !activity.equals("") && !causeOfLoss.equals("") && !stage.equals("")) {
                String details = "Commodity: " + group + ", ActivityName: " + activity + 
                ", Stage: " + stage + ", Cause of Loss: " + causeOfLoss + ", Loss Percentage: " + lossPerc;
                diff.add(details);
            }
            if (activity.equals("")){
                activity = "No activity";
                String details = "Commodity: " + group + ", ActivityName: " + activity + 
                ", Stage: " + stage + ", Cause of Loss: " + causeOfLoss + ", Loss Percentage: " + lossPerc;
                diff.add(details);
            }
            if (causeOfLoss.equals("")){
                causeOfLoss = "No cause";
                String details = "Commodity: " + group + ", ActivityName: " + activity + 
                ", Stage: " + stage + ", Cause of Loss: " + causeOfLoss + ", Loss Percentage: " + lossPerc;
                diff.add(details);
            }
            if (stage.equals("")){
                stage = "No stage";
                String details = "Commodity: " + group + ", ActivityName: " + activity + 
                ", Stage: " + stage + ", Cause of Loss: " + causeOfLoss + ", Loss Percentage: " + lossPerc;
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
        // Finally we return all of the movies
        return diff;
    }
}

