package com.broadcom.springconsulting.spring_data_jdbc;

import org.jspecify.annotations.Nullable;
import org.springframework.data.annotation.Id;
import org.springframework.data.domain.Persistable;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Embedded;
import org.springframework.data.relational.core.mapping.Table;
import org.springframework.util.StringUtils;

@Table( "TABLE_ONE" )
public record TableOne(

        @Id
        @Embedded.Nullable
        TableOnePk id,

        @Column( "TEXT_ONE" )
        String textOne,

        @Column( "TEXT_TWO" )
        String textTwo,

        @Column( "TABLE_TWO_ID" )
        String tableTwoId

) implements Persistable<TableOnePk> {

    @Override
    public @Nullable TableOnePk getId() {

        return id;
    }

    @Override
    public boolean isNew() {

        return ( StringUtils.hasLength( tableTwoId ) );
    }

}
