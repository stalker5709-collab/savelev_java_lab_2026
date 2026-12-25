package config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.*;
import org.springframework.core.env.Environment;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;

@Configuration
@ComponentScan(basePackages = {"course.internal"})
@PropertySource(value = "application.properties")
public class ApplicationConfig {

    @Autowired
    private Environment environment;

    @Bean
    public JdbcTemplate jdbcTemplate(DataSource dataSource) {
        return new JdbcTemplate(dataSource);
    }

    @Bean
    @Primary
    public DataSource hikariDataSource() {
        String dbUrl = environment.getProperty("db.url");
        String dbUser = environment.getProperty("db.username");
        String dbPassword = environment.getProperty("db.password");
        String dbDriver = environment.getProperty("db.driver-class-name");
        Integer maxPoolSize = environment.getProperty("db.hikari.max-pool-size", Integer.class);

        HikariConfig config = new HikariConfig();
        config.setPassword(dbPassword);
        config.setUsername(dbUser);
        config.setJdbcUrl(dbUrl);
        config.setDriverClassName(dbDriver);
        config.setMaximumPoolSize(maxPoolSize);

        return new HikariDataSource(config);
    }
}