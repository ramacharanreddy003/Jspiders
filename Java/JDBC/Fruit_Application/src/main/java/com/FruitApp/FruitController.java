
package com.FruitApp;

import java.io.IOException;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/fruitdata")
public class FruitController extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String name = req.getParameter("name");
        String taste = req.getParameter("taste");

        Fruit fruit = new Fruit(name, taste);

        Service s = new Service();

        try {
            s.insertData(fruit);
            resp.getWriter().println("Fruit added successfully!");

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();

            resp.sendError(
                HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                "Unable to add fruit"
            );
        }
    }
}
