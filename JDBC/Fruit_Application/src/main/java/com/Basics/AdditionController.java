
package com.Basics;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/add")
public class AdditionController extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String n1 = req.getParameter("num1");
        String n2 = req.getParameter("num2");

        System.out.println("Number 1: " + n1);
        System.out.println("Number 2: " + n2);

        if (n1 == null || n2 == null ||
            n1.trim().isEmpty() || n2.trim().isEmpty()) {

            resp.sendRedirect("Addition.jsp");
            return;
        }

        int a = Integer.parseInt(n1.trim());
        int b = Integer.parseInt(n2.trim());

        int sum = a + b;

        req.setAttribute("sum", sum);

        req.getRequestDispatcher("/Addition.jsp").forward(req, resp);
    }
}
