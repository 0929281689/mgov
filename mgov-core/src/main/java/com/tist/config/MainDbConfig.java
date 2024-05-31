package com.tist.config;

import javax.persistence.EntityManagerFactory;
import javax.sql.DataSource;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.jdbc.DataSourceBuilder;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import com.tist.repository.BaseRepositoryImpl;
import com.zaxxer.hikari.HikariDataSource;

/**
 * 主資料庫設定
 * 
 * @author Franky
 */
@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(
    repositoryBaseClass = BaseRepositoryImpl.class,
    entityManagerFactoryRef = "entityManagerFactory",
    basePackages = { "com.tist.repository", "com.tist.helper.repository" })
public class MainDbConfig {

    @Value("${spring.jpa.show-sql}")
    private boolean showSql;

    @Value("${spring.jpa.generate-ddl}")
    private boolean generateDdl;

    @Value("${spring.jpa.database-platform}")
    private String databasePlatform;

    @Primary
    @Bean(name = "dataSource", destroyMethod = "close")
    @ConfigurationProperties(prefix = "spring.datasource")
    public DataSource dataSource(DataSourceProperties dataSourceProperties) {
        return DataSourceBuilder
            .create(dataSourceProperties.getClassLoader())
            .type(HikariDataSource.class)
            .build();
    }

    @Primary
    @Bean(name = "entityManagerFactory")
    public LocalContainerEntityManagerFactoryBean entityManagerFactory(
        EntityManagerFactoryBuilder builder,
        @Qualifier("dataSource") DataSource dataSource) {
        HibernateJpaVendorAdapter vendorAdapter = new HibernateJpaVendorAdapter();
        vendorAdapter.setShowSql(showSql);
        vendorAdapter.setGenerateDdl(generateDdl);
        if (!StringUtils.isEmpty(databasePlatform)) {
            vendorAdapter.setDatabasePlatform(databasePlatform);
        }

        LocalContainerEntityManagerFactoryBean factory = builder
            .dataSource(dataSource)
            .packages("com.tist.domain", "com.tist.helper.domain", "com.tist.jpa.convert")
            .persistenceUnit("main")
            .build();
        factory.setJpaVendorAdapter(vendorAdapter);
        return factory;
    }

    @Primary
    @Bean(name = "transactionManager")
    public PlatformTransactionManager transactionManager(
        @Qualifier("entityManagerFactory") EntityManagerFactory entityManagerFactory) {
        return new JpaTransactionManager(entityManagerFactory);
    }

}
