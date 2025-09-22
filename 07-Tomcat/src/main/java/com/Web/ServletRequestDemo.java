package com.Web;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Map;

public class ServletRequestDemo extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("get...");

//        获取参数键值对通用方法
        Map<String, String[]> parameterMap = req.getParameterMap();
        for (String key : parameterMap.keySet()){
            System.out.println(key+":");
            String[] values = parameterMap.get(key);
            for (String value : values){
                System.out.println(value+" ");
            }
            System.out.println();
        }

//        参数获取值,单个值是String getParameter(String s),多个值是String[] getParameterValues(String s)
        String username = req.getParameter("username");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

    }
}
