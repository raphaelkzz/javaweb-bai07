package exercises;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;
import java.io.IOException;
import java.sql.SQLException;
import java.util.Objects;

@WebServlet("/emailList")
public class EmailList extends HttpServlet {
    private SubscriberStore subscribers;

    @Override
    public void init() throws ServletException {
        try {
            DataSource pool = (DataSource) new InitialContext().lookup("java:comp/env/jdbc/MailingList");
            subscribers = new SubscriberStore(pool);
        } catch (NamingException | SQLException error) {
            throw new ServletException("Unable to open the mailing list.", error);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setHeader("Cache-Control", "no-store");
        request.getRequestDispatcher("/WEB-INF/email.jsp").forward(request, response);
    }

    private String field(HttpServletRequest request, String key) {
        String value = Objects.toString(request.getParameter(key), "").strip();
        request.setAttribute(key, value);
        return value;
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String email = field(request, "email");
        String firstName = field(request, "firstName");
        String lastName = field(request, "lastName");
        if (!"add".equals(request.getParameter("action"))) {
            doGet(request, response);
            return;
        }
        if (firstName.isBlank() || lastName.isBlank() || firstName.length() > 80 || lastName.length() > 80
                || email.length() > 120 || !email.matches("[^\\s@]+@[^\\s@]+\\.[^\\s@]+")
                || (email + firstName + lastName).chars().anyMatch(Character::isISOControl)) {
            request.setAttribute("error", "Enter a valid email address and both names.");
        } else {
            try {
                if (subscribers.add(email, firstName, lastName)) {
                    request.setAttribute("joined", true);
                } else {
                    request.setAttribute("error", "This email address already exists. Please enter another email address.");
                }
            } catch (SQLException error) {
                log("Subscription could not be saved.", error);
                response.setStatus(503);
                request.setAttribute("error", "Could not save your information. Please try again later.");
            }
        }
        doGet(request, response);
    }
}
