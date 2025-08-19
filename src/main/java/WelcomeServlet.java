import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Отображает приветственное сообщение после входа
 */
@WebServlet("/welcome")
public class WelcomeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Cookie[] cookies = req.getCookies();
        if (cookies != null) {
            for (Cookie c : cookies) {
                if (c.getName().equals("login")) {
                    String login = c.getValue();
                    resp.setContentType("text/html");
                    PrintWriter out = resp.getWriter();
                    out.println("<html><body>");
                    out.println("<h1>Hello, " + login + "!</h1>");
                    out.println("<form action='userInfo' method='GET'>");
                    out.println("<input type='submit' value='Get user info'/>");
                    out.println("</form>");
                    out.println("</body></html>");
                }
            }
        }
    }
}
