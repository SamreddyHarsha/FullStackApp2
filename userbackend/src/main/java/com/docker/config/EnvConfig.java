package com.docker.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.zaxxer.hikari.HikariDataSource;

import io.github.cdimascio.dotenv.Dotenv;

@Configuration
public class EnvConfig {

    @Bean
    public Dotenv dotenv() {
        return Dotenv.configure().ignoreIfMissing().load();
    }

    @Bean
    public HikariDataSource dataSource(Dotenv dotenv) {
        HikariDataSource ds = new HikariDataSource();
        ds.setJdbcUrl(dotenv.get("SPRING_DATASOURCE_URL"));
        ds.setUsername(dotenv.get("SPRING_DATASOURCE_USERNAME"));
        ds.setPassword(dotenv.get("SPRING_DATASOURCE_PASSWORD"));
        return ds;
    }
}
