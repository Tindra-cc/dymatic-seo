import db.Database;
import model.Usedata;

import java.sql.SQLException;

public class Test {
    public static void main(String[] args) throws SQLException, ClassNotFoundException {
        Database database = new Database();
        database.showConnect();
//        database.insert("小华","123456");
//        ArrayList<Usedata> usedata = database.getAlluser();
//        System.out.println("总表里面共有："+usedata.size());
//        for(Usedata each:usedata){
//            System.out.println(each.getId()+"------"+each.getName()+"------"+each.getPassword());
//        }

        Usedata usedata = database.getUser(3);
        System.out.println(usedata.getId()+usedata.getName());
        database.close();

 //       Usedata usedata = database.login(3,"123456");
//        System.out.println(usedata);
//        if (usedata==null){
//            System.out.println("该用户不存在或者密码错误");
//        }
//        else{
//            System.out.println("欢迎登录"+usedata.getName());
//        }

    }
}