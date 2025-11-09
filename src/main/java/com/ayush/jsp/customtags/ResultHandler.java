package com.ayush.jsp.customtags;

import jakarta.servlet.ServletRequest;
import jakarta.servlet.jsp.JspException;
import jakarta.servlet.jsp.JspWriter;
import jakarta.servlet.jsp.tagext.Tag;
import jakarta.servlet.jsp.tagext.TagSupport;

import java.io.IOException;
import java.sql.*;

public class ResultHandler extends TagSupport {
    Connection con;
    PreparedStatement pst;
    public ResultHandler() {
        String url = "jdbc:mysql://localhost:3306/mydb";
        String userName = "root";
        String password = "Ayush@3662";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(url, userName, password);
            String query= "select * from user where email = ?";
            pst = con.prepareStatement(query);
        } catch(SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    @Override
    public int doStartTag() throws JspException {
        ServletRequest req = pageContext.getRequest();
        String email = req.getParameter("email");
        try {
            pst.setString(1, email);
            ResultSet rs = pst.executeQuery();
            JspWriter out = pageContext.getOut();
            if(rs.next()) {
                out.print(rs.getString(1)+" ");
                out.println(rs.getString(2));
            } else {
                out.print("No such user exists!!!!");
            }
        } catch(SQLException | IOException e) {
            e.printStackTrace();
        }
        return Tag.SKIP_BODY;
    }

    @Override
    public void release() {
        try {
            pst.close();
            con.close();
        } catch(SQLException e) {
            e.printStackTrace();
        }
    }
}
