import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Отображает информацию о пользователе, полученную из сессии
 */
@WebServlet("/userInfo")
public class UserInfoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        String login = (String) session.getAttribute("login");
        String password = (String) session.getAttribute("password");
        req.setAttribute("login", login);
        req.setAttribute("password", password);
        req.getRequestDispatcher("/WEB-INF/userInfo.jsp").
            forward(req, resp);
    }
}
