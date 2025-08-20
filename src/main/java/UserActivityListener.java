import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.servlet.http.HttpSessionAttributeListener;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;
import java.time.LocalDateTime;

public class UserActivityListener implements HttpSessionListener {

    private final Logger logger = LoggerFactory.getLogger(UserActivityListener.class);

    @Override
    public void sessionCreated(HttpSessionEvent se) {
        String nameUser = se.getSession().getAttribute("login").toString();
        this.logger.info("userLoggedIn={}, {}", nameUser,LocalDateTime.now());
    }

    @Override
    public void sessionDestroyed(HttpSessionEvent se) {
        String nameUser = se.getSession().getAttribute("login").toString();
        this.logger.info("userExitedApp={}, {}",nameUser, LocalDateTime.now());
    }
}
