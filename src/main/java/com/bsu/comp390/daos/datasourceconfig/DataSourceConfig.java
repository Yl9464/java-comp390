package com.bsu.comp390.daos.datasourceconfig;

import javax.sql.DataSource;

import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;

@Configuration
public class DataSourceConfig {
    
    @ConfigurationProperties(prefix = "spring.datasource")
    @Bean
    public DataSourceProperties getDataSourceProperties(){
        return new DataSourceProperties();
    }

    @Bean
    public DataSource getDataSource(){
        return getDataSourceProperties().initializeDataSourceBuilder().build();
    }

    @Bean
    public JdbcTemplate getJdbcTemplate(DataSource dataSource) {
        return new JdbcTemplate(dataSource);
    }

    @Bean
    public NamedParameterJdbcTemplate getNamedJdbcTemplate(DataSource dataSource){
        return new NamedParameterJdbcTemplate(dataSource);
    }
}
// @Bean annotation registers the returned objects of those functions into the list of recognized Spring Beans.
// These will allow us to automatically determine which object is being referred when using the annotation ‘Autowired’. 

//COnfigurationProperties parametes 'prefix' is depend on properteis in the applicaiton.properties files 
//in this case 'spring.datasource' properties automiatcally get attached to the obj returned by getDataSourceProperties()

//For multiple databases use the ‘Qualifier’ annotation with the ‘Bean’ annotation. Spring will know which Bean to return 
//when there are multiple of the same type. The ‘Qualifier’ annotation will be useful when using the ‘Autowired’ annotation.