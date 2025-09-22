package com.Web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.net.URLDecoder;

@WebServlet(urlPatterns = "/demo2")
public class ServletDemo2 extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String method = req.getMethod();
        String contextPath = req.getContextPath();
        StringBuffer requestURL = req.getRequestURL();
        String requestURI = req.getRequestURI();
        String queryString = req.getQueryString();

        System.out.println("method:" + method);
        System.out.println("contextPath:" + contextPath);
        System.out.println("requestURL:" + requestURL.toString());
        System.out.println("requestURI:" + requestURI);
        System.out.println("queryString:" + URLDecoder.decode(queryString, "utf-8"));

        String header = req.getHeader("user-agent");
        System.out.println(header);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        获取请求体
        req.setCharacterEncoding("utf-8");
/*        String body = req.getReader().readLine();
        System.out.println(body);*/

        String username = req.getParameter("username");
        System.out.println(username);
    }
}
