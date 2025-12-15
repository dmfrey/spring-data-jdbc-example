package com.broadcom.springconsulting.spring_data_jdbc;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jdbc.repository.config.EnableJdbcRepositories;
import org.springframework.data.relational.core.mapping.event.BeforeConvertCallback;

import java.util.UUID;

@Configuration
@EnableJdbcRepositories
public class DataConfiguration {

    @Bean
    BeforeConvertCallback<TableTwo> beforeConvertCallback() {

        return (entity ) -> {

            if( null == entity.idOne() ) {

                var id = UUID.randomUUID().toString();

                return new TableTwo( id, entity.textTwo(), entity.tableOne() );
            }

            return entity;
        };
    }

}
