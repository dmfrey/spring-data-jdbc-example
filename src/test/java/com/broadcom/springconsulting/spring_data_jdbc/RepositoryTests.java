package com.broadcom.springconsulting.spring_data_jdbc;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jdbc.test.autoconfigure.DataJdbcTest;
import org.springframework.context.annotation.Import;

import static org.assertj.core.api.Assertions.assertThat;

@DataJdbcTest
@Import( DataConfiguration.class )
public class RepositoryTests {

    @Autowired
    private TableTwoRepository subject;

    @Test
    void test() {

        var fakeTableOnePk = new TableOnePk( "id_one", "id_two", "id_three" );
        var fakeTableOne = new TableOne( fakeTableOnePk, "text one", "text two", null );
        var fakeTableTwo = new TableTwo( null, "some text", fakeTableOne );

        var actual = this.subject.save( fakeTableTwo );

        assertThat( actual ).isNotNull();
        assertThat( actual.idOne() ).isNotNull();
        assertThat( actual.tableOne().id() ).isNotNull();
        assertThat( actual.tableOne().tableTwoId() ).isEqualTo( actual.idOne() );

    }

}
