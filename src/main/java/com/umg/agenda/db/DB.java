package com.umg.agenda.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DB {

    // Variantes razonables de URL para tu caso
    private static final String[] CANDIDATE_URLS = new String[]{
        // 1) Nombre de equipo + BD "agenda" (sin puerto, instancia por defecto)
        "jdbc:sqlserver://DESKTOP-QV02VV2;databaseName=agenda;encrypt=true;trustServerCertificate=true",

        // 2) Localhost + BD "agenda" (sin puerto)
        "jdbc:sqlserver://localhost;databaseName=agenda;encrypt=true;trustServerCertificate=true",

        // 3) Nombre de equipo con instancia SQLEXPRESS (si la tuvieras)
        "jdbc:sqlserver://DESKTOP-QV02VV2\\SQLEXPRESS;databaseName=agenda;encrypt=true;trustServerCertificate=true",

        // 4) Localhost con instancia SQLEXPRESS (si la tuvieras)
        "jdbc:sqlserver://localhost\\SQLEXPRESS;databaseName=agenda;encrypt=true;trustServerCertificate=true",

        // 5) Nombre de equipo + puerto 1433 (si sabes que ES 1433)
        "jdbc:sqlserver://DESKTOP-QV02VV2:1433;databaseName=agenda;encrypt=true;trustServerCertificate=true"
    };

    private static final String USER = "sa";
    private static final String PASS = "Dubuisson911";

    public static Connection getConnection() throws SQLException {
        SQLException last = null;
        for (String url : CANDIDATE_URLS) {
            try {
                DriverManager.setLoginTimeout(5); // 5s por intento
                Connection cn = DriverManager.getConnection(url, USER, PASS);
                // Log de diagnóstico: a qué se conectó en realidad
                try (var st = cn.createStatement();
                     var rs = st.executeQuery("SELECT @@SERVERNAME AS srv, DB_NAME() AS db")) {
                    if (rs.next()) {
                        System.out.println("[OK] Conectado -> URL=" + url +
                                " | Servidor=" + rs.getString("srv") +
                                " | BD=" + rs.getString("db"));
                    }
                } catch (Exception ignore) {}
                return cn; // éxito
            } catch (SQLException e) {
                System.err.println("[FALLO] URL probada: " + url + " -> " + e.getMessage());
                last = e;
            }
        }
        // Si ninguna funcionó, lanza la última excepción con contexto
        throw new SQLException("No se pudo conectar con ninguna URL candidata. Revisa consola para detalle.", last);
    }
}
