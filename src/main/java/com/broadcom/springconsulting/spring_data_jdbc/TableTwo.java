package com.broadcom.springconsulting.spring_data_jdbc;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.MappedCollection;
import org.springframework.data.relational.core.mapping.Table;

@Table( "TABLE_TWO" )
public record TableTwo(

        @Id
        @Column( "ID_ONE" )
        String idOne,

        @Column( "TEXT_TWO" )
        String textTwo,

        @MappedCollection( idColumn = "TABLE_TWO_ID" )
        TableOne tableOne

) { }
