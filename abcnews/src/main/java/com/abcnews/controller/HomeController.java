package com.abcnews.controller;

import com.abcnews.dao.CategoryDAO;
import com.abcnews.dao.NewsDAO;
import com.abcnews.entity.Category;
import com.abcnews.entity.News;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "HomeController", urlPatterns = {"/home", ""}) 
public class HomeController extends HttpServlet {
    
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        CategoryDAO categoryDAO = new CategoryDAO();
        NewsDAO newsDAO = new NewsDAO();

        List<Category> listCategories = categoryDAO.getAllCategories();
        List<News> listHotNews = newsDAO.getTop5HotNews();
        List<News> listNewestNews = newsDAO.getTop5NewestNews();
        List<News> listHomeNews = newsDAO.getHomeNews();

        request.setAttribute("listCategories", listCategories);
        request.setAttribute("listHotNews", listHotNews);
        request.setAttribute("listNewestNews", listNewestNews);
        request.setAttribute("listHomeNews", listHomeNews);

        request.getRequestDispatcher("public/home.jsp").forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
}