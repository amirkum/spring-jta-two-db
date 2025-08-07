package ru.vodokanal07.metersupload.config;

import com.atomikos.jdbc.AtomikosDataSourceBean;
import com.microsoft.sqlserver.jdbc.SQLServerXADataSource;
import com.mysql.cj.jdbc.MysqlXADataSource;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;

import javax.sql.DataSource;

@Configuration
public class AppConfig {

    @Bean
    @ConfigurationProperties("spring.datasource.mysql")
    public DataSourceProperties mysqlDataSourceProperties() {
        return new DataSourceProperties();
    }

    @Bean
    @ConfigurationProperties("spring.datasource.mssql")
    public DataSourceProperties mssqlDataSourceProperties() {
        return new DataSourceProperties();
    }

    @Bean
    public DataSource mysqlDataSource() {
        MysqlXADataSource xaDataSource = mysqlDataSourceProperties()
                .initializeDataSourceBuilder()
                .type(MysqlXADataSource.class)
                .build();

        AtomikosDataSourceBean dataSource = new AtomikosDataSourceBean();
        dataSource.setXaDataSource(xaDataSource);
        dataSource.setUniqueResourceName("mysqlDatabase");
        dataSource.setPoolSize(2);

        return dataSource;
    }

    @Bean
    public DataSource mssqlDataSource() {
        SQLServerXADataSource xaDataSource = mssqlDataSourceProperties()
                .initializeDataSourceBuilder()
                .type(SQLServerXADataSource.class)
                .build();

        AtomikosDataSourceBean dataSource = new AtomikosDataSourceBean();
        dataSource.setXaDataSource(xaDataSource);
        dataSource.setUniqueResourceName("mssqlDatabase");
        dataSource.setPoolSize(2);

        return dataSource;
    }

    @Bean
    public NamedParameterJdbcTemplate mysqlJdbcTemplate() {
        return new NamedParameterJdbcTemplate(new JdbcTemplate(mysqlDataSource()));
    }

    @Bean
    public NamedParameterJdbcTemplate mssqlJdbcTemplate() {
        return new NamedParameterJdbcTemplate(new JdbcTemplate(mssqlDataSource()));
    }
}
