package com.example.web001;

import db.Database;
import model.Usedata;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;

@WebServlet(name = "LoginServlet",urlPatterns ="/Login" )
public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    //解决网页乱码问题
        response.setContentType("text/html;charset=utf-8");
        request.setCharacterEncoding("utf-8");
        response.setCharacterEncoding("utf-8");//设置编码

     int id = Integer.parseInt(request.getParameter("id"));
    String pwd = request.getParameter("pwd");
        PrintWriter out = response.getWriter();
        out.println("输入的账户为" + id + "输入的密码为" +pwd);
        try {
            Database database = new Database();
            Usedata usedata =database.login(id,pwd);
            out.println(usedata);
            if (usedata == null){
            out.println("该用户不存在或密码错误" + "<a href=\"http://localhost:8080/web001_war_exploded/\">返回登陆</a>");
            }
            else {
             out.println("欢迎登录" + usedata.getName());
            }
        } catch (ClassNotFoundException e) {
          e.printStackTrace();
            out.println("注册失败");
        } catch (SQLException throwables) {
            throwables.printStackTrace();
            out.println("注册失败2");
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    }

}
