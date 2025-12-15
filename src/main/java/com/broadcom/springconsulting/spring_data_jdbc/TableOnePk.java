package com.broadcom.springconsulting.spring_data_jdbc;

import org.springframework.data.relational.core.mapping.Column;

public record TableOnePk(

        @Column( "ID_ONE" )
        String idOne,

        @Column( "ID_TWO" )
        String idTwo,

        @Column( "ID_THREE" )
        String idThree

) { }
