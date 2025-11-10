package com.example.sms.util;
import java.io.InputStream;import java.sql.*;import java.util.Properties;
public class DBUtil {
 private static String url; private static String username; private static String password;
 static { try(InputStream in=DBUtil.class.getClassLoader().getResourceAsStream("db.properties")){
   Properties props=new Properties(); props.load(in);
   url=props.getProperty("db.url"); username=props.getProperty("db.username"); password=props.getProperty("db.password");
   Class.forName("com.mysql.cj.jdbc.Driver"); }catch(Exception e){throw new RuntimeException("Failed to load DB config",e);} }
 public static Connection getConnection() throws SQLException {return DriverManager.getConnection(url,username,password);}
}
