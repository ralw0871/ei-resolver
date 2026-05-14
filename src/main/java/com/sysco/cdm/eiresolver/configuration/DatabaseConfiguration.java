package com.sysco.cdm.eiresolver.configuration;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;

import javax.sql.DataSource;

/**
 * Database configuration class.
 *
 * @author : ralw0871
 * date : 12/3/25
 */
@Slf4j
@Configuration
public class DatabaseConfiguration {

    @Value("${database.pricing.url}")
    private String pricingUrl;

    @Value("${database.pricing.username}")
    private String pricingUsername;

    @Value("${database.pricing.password}")
    private String pricingPassword;

    @Value("${database.default.driver-class-name}")
    private String driverClassName;

    @Value("${database.default.minimum-idle}")
    private int minimumIdle;

    @Value("${database.default.maximum-pool-size}")
    private int maximumPoolSize;

    @Value("${database.default.idle-timeout}")
    private long idleTimeout;

    @Value("${database.default.connection-timeout}")
    private long connectionTimeout;

    @Value("${database.default.max-lifetime}")
    private long maxLifetime;

    @Value("${database.default.connection-test-query}")
    private String connectionTestQuery;

    @Value("${database.default.validation-timeout}")
    private long validationTimeout;

    @Value("${database.default.leak-detection-threshold}")
    private long leakDetectionThreshold;

    @Bean(value = "pricingDataSource")
    public DataSource pricingDataSource() {
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl(pricingUrl);
        config.setUsername(pricingUsername);
        config.setPassword(pricingPassword);
        config.setDriverClassName(driverClassName);
        config.setMinimumIdle(minimumIdle);
        config.setMaximumPoolSize(maximumPoolSize);
        config.setIdleTimeout(idleTimeout);
        config.setConnectionTimeout(connectionTimeout);
        config.setMaxLifetime(maxLifetime);
        config.setConnectionTestQuery(connectionTestQuery);
        config.setValidationTimeout(validationTimeout);
        config.setLeakDetectionThreshold(leakDetectionThreshold);
        config.setPoolName("pricing-hikari-pool");

        log.info("Pricing DB  | url={} | user={} | password={}",
                pricingUrl, pricingUsername, maskPassword(pricingPassword));
        return new HikariDataSource(config);
    }

    @Bean(name = "pricingJdbcTemplate")
    public NamedParameterJdbcTemplate pricingJdbcTemplate(@Qualifier("pricingDataSource") DataSource dataSource) {
        return new NamedParameterJdbcTemplate(dataSource);
    }

    private String maskPassword(String password) {
        if (password == null || password.isEmpty()) return "[NOT SET]";
        if (password.length() <= 2) return "****";
        return password.substring(0, 2) + "****";
    }
}
