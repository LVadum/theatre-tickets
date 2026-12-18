package ua.ntu.theatre.dao;
import ua.ntu.theatre.config.Db;
import ua.ntu.theatre.model.User;
import java.sql.*;
import java.util.Optional;

public class UserDao {
    public Optional<User> byEmail(String email) throws SQLException {
        String q="SELECT id,full_name,email,role FROM app_user WHERE email=?";
        try(Connection c=Db.dataSource().getConnection(); PreparedStatement p=c.prepareStatement(q)) {
            p.setString(1,email); try(ResultSet r=p.executeQuery()) { return r.next()?Optional.of(new User(r.getLong(1),r.getString(2),r.getString(3),r.getString(4))):Optional.empty(); }
        }
    }
    public String passwordHash(String email) throws SQLException {
        try(Connection c=Db.dataSource().getConnection();PreparedStatement p=c.prepareStatement("SELECT password_hash FROM app_user WHERE email=?")) { p.setString(1,email); try(ResultSet r=p.executeQuery()){return r.next()?r.getString(1):null;} }
    }
    public void create(String name,String email,String hash) throws SQLException {
        try(Connection c=Db.dataSource().getConnection();PreparedStatement p=c.prepareStatement("INSERT INTO app_user(full_name,email,password_hash,role) VALUES(?,?,?,'VIEWER')")) {p.setString(1,name);p.setString(2,email);p.setString(3,hash);p.executeUpdate();}
    }
}
