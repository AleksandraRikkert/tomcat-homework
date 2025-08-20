import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.*;
import java.util.HashMap;
import java.util.Map;

/**
 * Обрабатывает запросы на вход пользователя
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private Map<String, String> usersList =  new HashMap<>();

    @Override
    public void init() throws ServletException {
        usersList.put("Slava", "1234S");
        usersList.put("Misha", "4567M");
        usersList.put("Alina", "7894A");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("login.html");
             BufferedReader reader = new BufferedReader(new InputStreamReader(is)))
        {
            while (reader.ready()) {

                resp.getWriter().println(reader.readLine());
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String login = req.getParameter("login");
        String password = req.getParameter("password");

        if(!usersList.containsKey(login)) {
            resp.setContentType("text/html");
            resp.getWriter().println("<h1> Incorrect login or password entered!</h1>");

        } else if (!usersList.get(login).equals(password)){
            resp.setContentType("text/html");
            resp.getWriter().println("<h1> Incorrect login or password entered!</h1>");

        }  else if (this.usersList.get(login).equals(password)){
            HttpSession session = req.getSession();
            session.setAttribute("login", login);
            session.setAttribute("password", password);
            Cookie cookie = new Cookie("login", login);
            cookie.setMaxAge(60*60*24);
            resp.addCookie(cookie);
            resp.sendRedirect(req.getContextPath() + "/welcome");
        }
    }
}
