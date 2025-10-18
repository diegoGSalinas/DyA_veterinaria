package Capa_Datos.Impl;

import Capa_Persistencia.Entidades.Mascota;
import Capa_Datos.Exceptiones.DAOException;
import utils.MySQLConexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.sql.Date;
import java.util.List;

public class DAOConsultaMascotaImpl implements Capa_Datos.Interfaces.DAOConsultaMascota {

    private MySQLConexion conexionDB = new MySQLConexion();

    private final String SQL_SELECT = "SELECT idMascota, nombre, especie, raza,"
            + "fechaNacimiento, sexo, peso, propietario, historial FROM Mascotas ";
    private final String SQL_RANGO_FECHAS = SQL_SELECT + "WHERE fechaNacimiento BETWEEN ? AND ?";
    private final String SQL_POR_RAZA = SQL_SELECT + "WHERE raza = ?";
    private final String SQL_POR_ESPECIE = SQL_SELECT + "WHERE especie = ?";
    private final String SQL_ESPECIES = "SELECT DISTINCT especie FROM Mascotas WHERE especie IS NOT NULL ORDER BY especie";
    private final String SQL_RAZAS = "SELECT DISTINCT raza FROM Mascotas WHERE raza IS NOT NULL AND raza != '' ORDER BY raza";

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

    private List<Mascota> ejecutarConsulta(String sql, Object... params) throws DAOException {
        List<Mascota> lista = new ArrayList<>();
        Connection conn = null;

        try {
            conn = conexionDB.getConexion();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                for (int i = 0; i < params.length; i++) {
                    if (params[i] instanceof String) {
                        ps.setString(i + 1, (String) params[i]);
                    } else if (params[i] instanceof Date) {
                        ps.setDate(i + 1, (Date) params[i]);
                    }
                }

                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        lista.add(convertir(rs));
                    }
                }
            }
        } catch (SQLException e) {
            throw new DAOException("Error en consulta de mascotas: " + e.getMessage(), e);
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
    public List<Mascota> buscarPorRangoFechas(LocalDate fechaDesde, LocalDate fechaHasta) throws DAOException {
        Date sqlFechaDesde = Date.valueOf(fechaDesde);
        Date sqlFechaHasta = Date.valueOf(fechaHasta);

        return ejecutarConsulta(SQL_RANGO_FECHAS, sqlFechaDesde, sqlFechaHasta);
    }

    @Override
    public List<Mascota> buscarPorRaza(String raza) throws DAOException {
        return ejecutarConsulta(SQL_POR_RAZA, raza);
    }

    @Override
    public List<Mascota> buscarPorEspecie(String especie) throws DAOException {
        return ejecutarConsulta(SQL_POR_ESPECIE, especie);
    }

    @Override
    public List<String> listarEspecies() throws DAOException {
        List<String> especies = new ArrayList<>();
        Connection conn = null;

        try {
            conn = conexionDB.getConexion();
            try (PreparedStatement ps = conn.prepareStatement(SQL_ESPECIES); ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    especies.add(rs.getString("especie"));
                }
            }
        } catch (SQLException e) {
            throw new DAOException("Error al listar especies únicas: " + e.getMessage(), e);
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                }
            }
        }
        return especies;
    }

    @Override
    public List<String> listarRazas() throws DAOException {
        List<String> razas = new ArrayList<>();
        Connection conn = null;

        try {
            conn = conexionDB.getConexion();

            try (PreparedStatement ps = conn.prepareStatement(SQL_RAZAS); ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    razas.add(rs.getString("raza"));
                }
            }
        } catch (SQLException e) {
            throw new DAOException("Error al listar razas únicas: " + e.getMessage(), e);
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                }
            }
        }
        return razas;
    }

}
