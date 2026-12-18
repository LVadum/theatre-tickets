package ua.ntu.theatre.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import javax.sql.DataSource;

public final class Db {
    private static final HikariDataSource DS = create();
    private Db() {}
    private static HikariDataSource create() {
        HikariConfig c = new HikariConfig();
        c.setJdbcUrl(System.getenv().getOrDefault("APP_DB_URL", "jdbc:mysql://localhost:3306/theatre_tickets?useUnicode=true&characterEncoding=UTF-8&serverTimezone=Europe/Kyiv"));
        c.setUsername(System.getenv().getOrDefault("APP_DB_USER", "theatre_app"));
        c.setPassword(System.getenv().getOrDefault("APP_DB_PASSWORD", "change_me"));
        c.setDriverClassName("com.mysql.cj.jdbc.Driver"); c.setMaximumPoolSize(10); c.setMinimumIdle(2);
        c.setPoolName("theatre-pool"); return new HikariDataSource(c);
    }
    public static DataSource dataSource() { return DS; }
}
