package ru.elfracturado.repository;

import org.jooq.DSLContext;
import org.jooq.SQLDialect;
import org.jooq.impl.DSL;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnection {

    private static final String URL = "jdbc:sqlite:src/main/resources/motivator.db";

    public static DSLContext createContext() {
        try {
        Connection connection = DriverManager.getConnection(URL);
        return DSL.using(connection, SQLDialect.SQLITE);
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка подключения к SQLite", e);
        }
    }
}
