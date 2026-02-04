package com.example;

import java.io.IOException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/search")
public class SearchServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        // Get the value from the HTML input field named "query"
        String query = request.getParameter("query");
        
        // Check if user actually typed something
        if (query != null && !query.trim().isEmpty()) {
            // Assignment 2 requirement: Redirect to Google
            response.sendRedirect("https://www.google.com/search?q=" + query);
        } else {
            // If empty, just go back to the fetch page
            response.sendRedirect("fetch.html");
        }
    }
}