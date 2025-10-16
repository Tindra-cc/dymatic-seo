package db;

import model.Usedata;

import java.sql.*;
import java.util.ArrayList;

public class Database {
    Connection conn = null;
    public Database() throws ClassNotFoundException, SQLException {
        Class.forName("com.mysql.cj.jdbc.Driver");//注册驱动
        this.conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/web001?serverTimezone=GMT%2B8","root","1234");
    }
    public void showConnect(){
        if (conn==null){
            System.out.println("数据库连接失败");
        }else {
            System.out.println("数据库连接成功");
        }

    }
    //关闭连接
    public void close() throws SQLException {
        conn.close();
    }
    //在login表里面添加数据
    public void insert(String name,String pwd) throws SQLException {
        PreparedStatement prep = conn.prepareStatement("insert into web001.login value (null ,?,?)");
        prep.setString(1,name);
        prep.setString(2,pwd);
        prep.execute();
    }
    public ArrayList<Usedata> getAlluser() throws SQLException {
        ArrayList<Usedata> uselist = new ArrayList<Usedata>();
        PreparedStatement prep = conn.prepareStatement("select * from web001.login");
        prep.execute();
        ResultSet resultSet =prep.executeQuery();
        while (resultSet.next()){
            int myid = resultSet.getInt("id");
            String myname = resultSet.getString("name");
            String mypwd = resultSet.getString("password");
            uselist.add(new Usedata(myid,myname,mypwd));
        }
        return uselist;
    }
    //在表里查询数据
    public Usedata getUser(int id) throws SQLException {
        PreparedStatement prep = conn.prepareStatement("select * from web001.login where id=?");
        prep.setInt(1,id);
        prep.execute();
        ResultSet resultSet =prep.executeQuery();
        if (resultSet.next()){
            int myid = resultSet.getInt("id");
            String myname = resultSet.getString("name");
            String mypwd = resultSet.getString("password");
            return new Usedata(myid,myname,mypwd);
        }
        return null;
    }

    public Usedata login(int id,String pwd) throws SQLException {
        PreparedStatement prep = conn.prepareStatement("select  web001.login.password from web001.login where id=?");
        prep.setInt(1,id);
        prep.execute();
        ResultSet resultSet = prep.executeQuery();
        if(resultSet.next()){
            String mypwd = resultSet.getString("password");
            if(pwd.equals(mypwd)){
                return getUser(id);
            }
            else
                return null;
        }
        else
            return null;
    }
}