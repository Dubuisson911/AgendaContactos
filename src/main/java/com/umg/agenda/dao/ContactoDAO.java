package com.umg.agenda.dao;

import com.umg.agenda.db.DB;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ContactoDAO {
    private static final String SQL_INSERT =
        "INSERT INTO dbo.Contactos(nombre, telefono, notas) VALUES (?,?,?)";

    public static int insertar(String nombre, String telefono, String notas) throws SQLException {
    try (Connection cn = DB.getConnection();
         PreparedStatement ps = cn.prepareStatement(SQL_INSERT)) {
        ps.setString(1, nombre);
        ps.setString(2, telefono);
        ps.setString(3, notas);
        return ps.executeUpdate();
    } catch (Exception e) {
        throw new SQLException("No se pudo obtener la conexión a la BD", e);
    }
}

}
