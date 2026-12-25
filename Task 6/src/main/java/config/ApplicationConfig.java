package config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import jakarta.persistence.EntityManagerFactory;
import org.springframework.context.annotation.*;
import org.springframework.core.env.Environment;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.TransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;
import java.util.Properties;

@Configuration
@EnableTransactionManagement
@ComponentScan(basePackages = {"course.internal"})
@PropertySource(value = "application.properties")
public class ApplicationConfig {

    @Bean
    public DataSource dataSource(Environment environment) {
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

        if (maxPoolSize == null) {
            throw new IllegalArgumentException("MaxPoolSize undefined");
        }

        config.setMaximumPoolSize(maxPoolSize);

        return new HikariDataSource(config);
    }

    @Bean
    public LocalContainerEntityManagerFactoryBean entityManagerFactory(DataSource dataSource, Environment environment) {
        LocalContainerEntityManagerFactoryBean factory = new LocalContainerEntityManagerFactoryBean();
        factory.setPackagesToScan("course.internal.domain");
        factory.setDataSource(dataSource);
        factory.setJpaVendorAdapter(new HibernateJpaVendorAdapter());

        Properties properties = new Properties();
        properties.setProperty("hibernate.hbm2ddl.auto", environment.getProperty("hibernate.hbm2ddl.auto"));
        properties.setProperty("hibernate.show_sql", environment.getProperty("hibernate.show_sql"));
        properties.setProperty("hibernate.format_sql", environment.getProperty("hibernate.format_sql"));

        factory.setJpaProperties(properties);

        return factory;
    }

    @Bean
    public TransactionManager transactionManager(EntityManagerFactory entityManagerFactory) {
        return new JpaTransactionManager(entityManagerFactory);
    }
}