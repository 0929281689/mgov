package com.tist.jpa.dialect;

import java.sql.Types;

import org.hibernate.dialect.SQLServer2008Dialect;

public class MsSqlServerDialect extends SQLServer2008Dialect {
    private static final int NVARCHAR_MAX_LENGTH = 4000;

    public MsSqlServerDialect() {
        super();
        registerColumnType(Types.VARCHAR, NVARCHAR_MAX_LENGTH, "nvarchar($l)");
        registerColumnType(Types.VARCHAR, "nvarchar(max)");
        registerColumnType(Types.TIMESTAMP, "datetime");
        registerColumnType(Types.DATE, "datetime");
    }

}
