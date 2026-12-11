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

@WebServlet("/login")
public class LoginController extends HttpServlet {

    private UserDaoImpl userDao;

    @Override
    public void init() throws ServletException {
        userDao = new UserDaoImpl();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session != null && session.getAttribute("loggedInUser") != null) {
            resp.sendRedirect(req.getContextPath() + "/restaurant");
            return;
        }

        req.getRequestDispatcher("/Login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        String email = req.getParameter("email");
        String password = req.getParameter("password");

        if (email == null || email.trim().isEmpty()
                || password == null || password.isEmpty()) {
            req.setAttribute("errorMessage", "Email and password are required.");
            req.getRequestDispatcher("/Login.jsp").forward(req, resp);
            return;
        }

        User user = userDao.getUserByEmail(email.trim());

        if (user == null || !password.equals(user.getPassword())) {
            req.setAttribute("errorMessage", "Invalid email or password.");
            req.getRequestDispatcher("/Login.jsp").forward(req, resp);
            return;
        }

        HttpSession session = req.getSession();
        Object returnTo = session.getAttribute("returnTo");
        session.removeAttribute("returnTo");
        req.changeSessionId();
        user.setPassword(null);
        session.setAttribute("loggedInUser", user);
        session.setAttribute("loginSuccessMessage", "Login successful");

        String destination = returnTo instanceof String ? (String) returnTo : "/restaurant";
        if (!destination.startsWith("/") || destination.startsWith("//")) destination = "/restaurant";
        resp.sendRedirect(req.getContextPath() + destination);
    }
}