package Capa_Datos.Impl;

import Capa_Datos.Interfaces.DAOLecturaMascota;
import Capa_Persistencia.Entidades.Mascota;
import Capa_Datos.Exceptiones.DAOException;
import utils.MySQLConexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DAOLecturaMascotaImpl implements DAOLecturaMascota {

    private MySQLConexion conexionDB = new MySQLConexion();

    private final String SQL_LISTAR = "SELECT idMascota, nombre, especie, raza,"
            + "fechaNacimiento, sexo, peso, propietario, historial FROM Mascotas";
    private final String SQL_POR_ID = "SELECT idMascota, nombre, especie, raza,"
            + "fechaNacimiento, sexo, peso, propietario, historial FROM Mascotas WHERE idMascota = ?";

    private Mascota convertir(ResultSet rs) throws SQLException {
        Mascota mascota = new Mascota();
        mascota.setIdMascota(rs.getInt("idMascota"));
        mascota.setNombre(rs.getString("nombre"));
        mascota.setEspecie(rs.getString("especie"));
        mascota.setRaza(rs.getString("raza"));
        mascota.setFechaNacimiento(rs.getDate("fechaNacimiento").toLocalDate());
        mascota.setSexo(rs.getString("sexo"));
        mascota.setPeso(rs.getDouble("peso"));
        mascota.setPropietario(rs.getString("propietario"));
        mascota.setHistorial(rs.getString("historial"));
        return mascota;
    }

    @Override
    public List<Mascota> listarTodas() throws DAOException {
        List<Mascota> lista = new ArrayList<>();
        Connection conn = null;

        try {
            conn = conexionDB.getConexion();

            try (
                    PreparedStatement ps = conn.prepareStatement(SQL_LISTAR); ResultSet rs = ps.executeQuery();) {
                while (rs.next()) {
                    lista.add(convertir(rs));
                }
            }
        } catch (SQLException e) {
            throw new DAOException("Error al listar todas las mascotas: " + e.getMessage(), e);
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    System.err.println("Error al cerrar la conexión: " + e.getMessage());
                }
            }
        }
        return lista;
    }

    @Override
    public Mascota obtenerMascotaPorId(int idMascota) throws DAOException {
        Mascota mascota = null;
        Connection conn = null;

        try {
            conn = conexionDB.getConexion();

            try (PreparedStatement ps = conn.prepareStatement(SQL_POR_ID)) {

                ps.setInt(1, idMascota);

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        mascota = convertir(rs);
                    }
                }
            }
        } catch (SQLException e) {
            throw new DAOException("Error al obtener la mascota con ID " + idMascota + ": " + e.getMessage(), e);
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    System.err.println("Error al cerrar la conexión: " + e.getMessage());
                }
            }
        }
        return mascota;
    }

}
