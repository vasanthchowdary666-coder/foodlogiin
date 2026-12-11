package com.tap.contoller;

import java.io.IOException;
import com.tap.daoimp.UserDaoImpl;
import com.tap.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/signup")
public class SignupController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private UserDaoImpl userDao;

    @Override
    public void init() throws ServletException { userDao = new UserDaoImpl(); }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session != null && session.getAttribute("loggedInUser") != null) {
            resp.sendRedirect(req.getContextPath() + "/restaurant");
            return;
        }
        req.getRequestDispatcher("/signup.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String username = value(req, "username");
        String email = value(req, "email").toLowerCase();
        String password = req.getParameter("password");
        String phone = value(req, "phone");
        String address = value(req, "address");

        if (username.isEmpty() || email.isEmpty() || password == null || password.isEmpty()) {
            req.setAttribute("errorMessage", "Name, email, and password are required.");
            req.getRequestDispatcher("/signup.jsp").forward(req, resp);
            return;
        }
        if (password.length() < 6) {
            req.setAttribute("errorMessage", "Password must contain at least 6 characters.");
            req.getRequestDispatcher("/signup.jsp").forward(req, resp);
            return;
        }
        if (userDao.getUserByEmail(email) != null) {
            req.setAttribute("errorMessage", "An account with that email already exists.");
            req.getRequestDispatcher("/signup.jsp").forward(req, resp);
            return;
        }

        User user = new User();
        user.setUsername(username);
        user.setEmail(email);
        user.setPassword(password);
        user.setPhone(phone);
        user.setAddress(address);
        user.setRole("customer");
        int userId = userDao.addUser(user);
        if (userId <= 0) {
            req.setAttribute("errorMessage", "We could not create your account. Please try again.");
            req.getRequestDispatcher("/signup.jsp").forward(req, resp);
            return;
        }

        user.setUserId(userId);
        user.setPassword(null);
        HttpSession session = req.getSession();
        Object returnTo = session.getAttribute("returnTo");
        session.removeAttribute("returnTo");
        req.changeSessionId();
        session.setAttribute("loggedInUser", user);
        session.setAttribute("loginSuccessMessage", "Account created successfully");

        String destination = returnTo instanceof String ? (String) returnTo : "/restaurant";
        if (!destination.startsWith("/") || destination.startsWith("//")) destination = "/restaurant";
        resp.sendRedirect(req.getContextPath() + destination);
    }

    private String value(HttpServletRequest req, String name) {
        String value = req.getParameter(name);
        return value == null ? "" : value.trim();
    }
}
