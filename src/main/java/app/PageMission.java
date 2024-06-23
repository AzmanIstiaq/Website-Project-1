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

public class PageMission implements Handler {

    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/mission.html";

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
               "<title>Our Mission</title>";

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
                <a href='/'><img src='website-logo.png' href='/'>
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
        //         <h1>Our Mission</h1>
        //     </div>
        // """;
      html = html + "<div class ='combined'>";
        // Add Div for page Content
        html = html + "<div class='mission'>";
        html = html + "<h2> Mission Statement </h2>";

        // Add HTML for the page content
        html = html + """
            <p>Our aim is to reduce food loss around the world as it is a major problem worldwide, affecting
            many people. According to <b>OzHarvest</b>, there is enough food that is made that can nourish 
            the entire world! Where one third of all food that is made is wasted. This is why we want to educate
            users on our website about this issue. Our website provides data of all ranges about the issue
            of food loss and will make people know how exactly food loss is happening. Food loss is the decrease in the
            amount of food due to decisions that occur in the supply stage. Where it is food that was aimed for the purpose
            of eating but that is thrown away in the end. Causes of food loss can include inefficient packaging, issues 
            in transport and ineffective storage, which all are linked to the supply stage.</p></div>
            """;

            html = html + "<div class= 'worldmap'>" +
                    "<div class = 'image'> <img class = 'map' src = worldmap.jpg width = '500' height = '250'> </div>" +
                "</div>";
            html = html + "</div>";

            html = html + "<div class ='combined1'>";

        html = html + "<div class = 'steps'><h2> Steps/tips on how to use the website </h2>";
        html = html + """
                <ol>
                <li> Access any page through the elements on the Navigation bar </li>
                <li> Then, select a parametre, using either dropdown lists or by typing the parametres
                that you wish to enter </li>
                <li> After clicking submit on the website or hitting enter on your keyboard, the data will be presented in front of you
                to analyse and read </li>
                <li> Please select a relevant search which matches the parametre type (such as a number for the number of similar food groups) </li>
                <li> For advanced features such as sorting, you
                just need to rely on the arrow on the dropdown list to implement these features.</li>
                <li> Make sure to enter and select all fields on the website, to be able to access the food
                loss data, otherwise error messages will come.</li>
                <li> The data will be presented in tables, where each choice that you enter, will be clearly visible 
                unless the data is not available.
                <li> The Loss Percentage difference column on the Food Group and Country Yearly comparison pages
                demonstrates the amount of food loss in percentage that has been wasted between the start year you've
                selected and the end year. </li>
                <li> The Money Difference column on the Food Group and Country Yearly comparison pages highlights the
                amount of money that was wasted between your chosen start year and end year. </li>
                </ol></div>
                """;

                html = html + "<div class= 'apple'>" +
                "<div class = 'image'> <img class = 'apple' src = apple.PNG width = '550' height = '260'> </div>" +
            "</div>";
            html = html + "</div>";

        JDBCConnection jdbc = new JDBCConnection();
        // html = html + "</div>";
        
        

        ArrayList<Personas> personas123 = jdbc.getPersonas();
        html = html + "<br></br><h2 class = 'pheader'> Personas </h2>";    
        html = html + "<div class='personasbox'>";
             

        
        for (Personas persona1234 : personas123) {
            html = html + "<div class='persona'>";
            html = html + "<div class= 'image'>" +
                    "<div class = 'image'> <img class = 'personapicture' src = '" + persona1234.getImage() + "' width = '200' height = '200'> </div>" +
                "</div>";
            html = html + "<p><b><u> Name</u></b>: " + persona1234.getName() + "</p>";
            html = html + "<b> <u> Needs of " + persona1234.getName() + "</u></b>";

            html = html + "<ul>";
            for (String need : persona1234.getNeeds()){
                html = html + "<li>" + need + "</li>";
            }
            html = html + "</ul>";

            html = html + "<b> <u>Goals of " + persona1234.getName() + "</u></b> ";

            html = html + "<ul>";
            for (String goal : persona1234.getGoals()){
                html = html + "<li>" + goal + "</li>";
            }
            html = html + "</ul>";

            
            html = html + "</div><br></br>";
        }

        
        html = html + "</div>";

        // https://www.w3schools.com/java/java_for_loop.asp, THIS WAS FOR THE FOR LOOP REFRESHER 
        // 

        ArrayList<Student> student1234 = jdbc.getStudent();
        html = html + "<br><p><b>Authors</b>:<br> ";
        for (Student student: student1234) {
            html = html + student.getStudentName() + ", " + student.getStudentID() + "<br>";
        }
        html = html + "</p>";
        // html = html + "</div>";
        // Footer
        html = html + "</div>";
        html = html + "</div>";
        html = html + """
            <div class='footer'>
                <h2>Links to other pages</h2>
                <div class="footer-links">
                <a href ='/'>Homepage</a>
                <a href='page2A.html'>Country Yealy Comparison</a>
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


    
    

}
