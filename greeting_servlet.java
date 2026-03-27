2. Write a Java Servlet program named GreetingServlet that reads a name from
URL and displays
“Hello, [name]! Welcome to Servlet.”

1.How to write servlet program with .xml file 
Location  
Tomcat/ 
 └── webapps/ 
      └── myapp/ 
           ├── WEB-INF/ 
           │    ├── web.xml 
           │    └── classes/ 
                      └── info.class(info.java file)
/var/lib/tomcat/webapps/myapp/WEB-INF/ 
web.xml
<web-app>
    <servlet>
        <servlet-name>GreetingServlet</servlet-name>
        <servlet-class>GreetingServlet</servlet-class>
    </servlet>

    <servlet-mapping>
        <servlet-name>GreetingServlet</servlet-name>
        <url-pattern>/greet</url-pattern>
    </servlet-mapping>
</web-app>


/var/lib/tomcat/webapps/myapp/WEB-INF/classes/  
.java file (Servlet)
vim GreetingServlet.java
import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class GreetingServlet extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Read name from URL parameter
        String name = request.getParameter("name");

        out.println("<html><body>");

        if(name != null && !name.isEmpty()) {
            out.println("<h2>Hello, " + name + "! Welcome to Servlet.</h2>");
        } else {
            out.println("<h2>Please provide your name in URL.</h2>");
        }

        out.println("</body></html>");
    }
}

run :1.Compile it(java file) and run restart tomcat Server 
  
2.Javac info.java 
3.sudo systemctl restart tomcat 
 
 
Go ON browser                    
How to run on browser 
http://localhost:8080/myapp/RequestInfoServlet