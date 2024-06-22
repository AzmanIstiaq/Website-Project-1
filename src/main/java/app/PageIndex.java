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

public class PageIndex implements Handler {

    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/";

    @Override
    public void handle(Context context) throws Exception {
        // Create a simple HTML webpage in a String
        String html = "<html>";
        

        // Add some Header information
        html = html + "<head <link rel=\"preconnect\" href=\"https://fonts.googleapis.com\">\r\n" + //
                        "<link rel=\"preconnect\" href=\"https://fonts.gstatic.com\" crossorigin>\r\n" + //
                        "<link href=\"https://fonts.googleapis.com/css2?family=Montserrat:ital,wght@0,100..900;1,100..900&family=Poppins:ital,wght@0,100;0,200;0,300;0,400;0,500;0,600;0,700;0,800;0,900;1,100;1,200;1,300;1,400;1,500;1,600;1,700;1,800;1,900&display=swap\" rel=\"stylesheet\"<link rel=\"preconnect\" href=\"https://fonts.googleapis.com\">\r\n" + //
                        "<link rel=\"preconnect\" href=\"https://fonts.gstatic.com\" crossorigin>\r\n" + //
                        "<link href=\"https://fonts.googleapis.com/css2?family=Montserrat:ital,wght@0,100..900;1,100..900&family=Poppins:ital,wght@0,100;0,200;0,300;0,400;0,500;0,600;0,700;0,800;0,900;1,100;1,200;1,300;1,400;1,500;1,600;1,700;1,800;1,900&display=swap\" rel=\"stylesheet\">" + 
               "<title>Homepage</title>";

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
            <a href='/'><div class='logo'>
                <img src='website-logo.png'>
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
        //         <h1>
        //             <img src='logo.png' class='top-image' alt='RMIT logo' height='75'>
        //             Homepage
        //         </h1>
        //     </div>
        // """;

        // Add Div for page Content
        html = html + "<div class='content'>";
        
        JDBCConnection jdbc = new JDBCConnection();
        ArrayList<Integer> minYear = jdbc.getMinYear();
        ArrayList<Integer> maxYear = jdbc.getMaxYear();
        ArrayList<Integer> maxFoodLoss = jdbc.getMaxFoodLoss();
        ArrayList<Integer> maxFoodLossYear = jdbc.getMaxFoodLossYear();
        ArrayList<String> commodityForMaxLoss = jdbc.getCommodityForMaxLoss();

        // Add HTML for the page content
        html = html + """
            <div id='main_div'>
                <div id='foodlosspicturediv'> <img id='foodlosspicture' src='rotten_food_picture.png'> </div>
                <div id='mainpagecontentdiv'>Data of food loss from year""";
        
            for (Integer year : minYear) {
                 html = html + " " + year;
            }
                
        html = html + " to ";
            for (Integer year : maxYear) {
                html = html + year + ".";
            }

        html = html + " Year ";
            for (Integer year : maxFoodLossYear) {
                html = html + year + " has the maximum percentage of food loss of ";
            }
            for (Integer loss : maxFoodLoss) {
                html = html + loss + "% ";
            } 

        html = html + "for the commodities: ";
            for (int i = 0; i < commodityForMaxLoss.size(); ++i) {
                if (i == (commodityForMaxLoss.size()-1)) {
                    html = html + "'" +
                            commodityForMaxLoss.get(i) + "'.";
                }
                else {
                    html = html + "'" + commodityForMaxLoss.get(i) + "', ";
                }
            }



        
        html = html +"</div></div>";
        html = html + "</div></div>";
        // Footer
        html = html + """
            <div class='footer'>
                <h2>Links to other pages</h2>
                <div class="footer-links">
                <a href='mission.html'>Our Mission</a>
                <a href='page2A.html'>Country Yearly Comparison</a>
                <a href='page2B.html'>Food Group Yearly Comparison</a>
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
}
