package Capa_Datos.Impl;

import Capa_Datos.Interfaces.DAOMantenimientoMascota;
import Capa_Persistencia.Entidades.Mascota;
import Capa_Datos.Exceptiones.DAOException;
import utils.MySQLConexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Date;

public class DAOMantenimientoMascotaImpl implements DAOMantenimientoMascota {

    private MySQLConexion conexionDB = new MySQLConexion();

    private final String SQL_INSERT
            = "INSERT INTO Mascotas (nombre, especie, raza, fechaNacimiento, sexo, peso, propietario, historial) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

    private final String SQL_UPDATE
            = "UPDATE Mascotas SET nombre=?, especie=?, raza=?, fechaNacimiento=?, sexo=?, peso=?, propietario=?, historial=? "
            + "WHERE idMascota=?";

    private final String SQL_DELETE
            = "DELETE FROM Mascotas WHERE idMascota = ?";

    @Override
    public void insertar(Mascota mascota) throws DAOException {
        Connection conn = null;

        try {
            conn = conexionDB.getConexion();
            try (PreparedStatement ps = conn.prepareStatement(SQL_INSERT)) {

                Date sqlFechaNacimiento = Date.valueOf(mascota.getFechaNacimiento());

                ps.setString(1, mascota.getNombre());
                ps.setString(2, mascota.getEspecie());
                ps.setString(3, mascota.getRaza());
                ps.setDate(4, sqlFechaNacimiento);
                ps.setString(5, mascota.getSexo());
                ps.setDouble(6, mascota.getPeso());
                ps.setString(7, mascota.getPropietario());
                ps.setString(8, mascota.getHistorial());

                ps.executeUpdate();

            }
        } catch (SQLException e) {
            throw new DAOException("Error al insertar la mascota: " + e.getMessage(), e);
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    System.err.println("Error al cerrar la conexión: " + e.getMessage());
                }
            }
        }
    }

    @Override
    public void actualizar(Mascota mascota) throws DAOException {
        Connection conn = null;

        try {
            conn = conexionDB.getConexion();
            try (PreparedStatement ps = conn.prepareStatement(SQL_UPDATE)) {

                Date sqlFechaNacimiento = Date.valueOf(mascota.getFechaNacimiento());

                ps.setString(1, mascota.getNombre());
                ps.setString(2, mascota.getEspecie());
                ps.setString(3, mascota.getRaza());
                ps.setDate(4, sqlFechaNacimiento);
                ps.setString(5, mascota.getSexo());
                ps.setDouble(6, mascota.getPeso());
                ps.setString(7, mascota.getPropietario());
                ps.setString(8, mascota.getHistorial());

                ps.setInt(9, mascota.getIdMascota());

                ps.executeUpdate();

            }
        } catch (SQLException e) {
            throw new DAOException("Error al actualizar la mascota con ID " + mascota.getIdMascota() + ": " + e.getMessage(), e);
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    System.err.println("Error al cerrar la conexión: " + e.getMessage());
                }
            }
        }
    }

    @Override
    public void eliminar(int idMascota) throws DAOException {
        Connection conn = null;

        try {
            conn = conexionDB.getConexion();
            try (PreparedStatement ps = conn.prepareStatement(SQL_DELETE)) {

                ps.setInt(1, idMascota);

                ps.executeUpdate();

            }
        } catch (SQLException e) {
            throw new DAOException("Error al eliminar la mascota con ID " + idMascota + ": " + e.getMessage(), e);
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    System.err.println("Error al cerrar la conexión: " + e.getMessage());
                }
            }
        }
    }

}
