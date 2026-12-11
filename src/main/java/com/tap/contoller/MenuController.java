package com.tap.contoller;

import java.io.IOException;
import java.util.List;

import com.tap.daoimp.MenuDaoImpl;
import com.tap.model.Menu;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/menu")
public class MenuController  extends HttpServlet{

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		int restaurantId;
		try {
			restaurantId = Integer.parseInt(req.getParameter("restaurantId"));
		} catch (NumberFormatException e) {
			resp.sendRedirect(req.getContextPath() + "/restaurant");
			return;
		}
		if (restaurantId <= 0) {
			resp.sendRedirect(req.getContextPath() + "/restaurant");
			return;
		}

		MenuDaoImpl menudao = new MenuDaoImpl();

		List<Menu> Menulist =  menudao.getMenusByRestaurantId(restaurantId);

		req.setAttribute("allmenus", Menulist);
		
		RequestDispatcher rd	= req.getRequestDispatcher("/Menu.jsp");
		rd.forward(req, resp);
	}
}
