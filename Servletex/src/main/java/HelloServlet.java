import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/hello")
public class HelloServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html: charset=UTF-8");
        PrintWriter out=resp.getWriter();
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("    <title>Simple Form</title>");
        out.println("</head>");
        out.println("<body>");
        out.println("    <h2>Hello World!</h2>");
        out.println("    <form action=\"submit\" method=\"POST\">");
        out.println("        <label for=\"name\">Name:</label><br>");
        out.println("        <input type=\"text\" id=\"name\" name=\"name\" required><br><br>");
        out.println("        <label for=\"email\">Email:</label><br>");
        out.println("        <input type=\"email\" id=\"email\" name=\"email\" required><br><br>");
        out.println("        <input type=\"submit\" value=\"Submit\">");
        out.println("    </form>");
        out.println("</body>");
        out.println("</html>");

    }
}
