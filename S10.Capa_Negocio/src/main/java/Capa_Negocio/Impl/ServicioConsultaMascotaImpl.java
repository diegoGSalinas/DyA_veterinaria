package Capa_Negocio.Impl;

import Capa_Datos.Exceptiones.DAOException;
import Capa_Negocio.Excepciones.NegocioException;
import Capa_Negocio.Interfaces.ServicioConsultaMascota;
import Capa_Datos.Interfaces.DAOConsultaMascota;
import Capa_Persistencia.Entidades.Mascota;
import java.time.LocalDate;
import java.util.List;

public class ServicioConsultaMascotaImpl implements ServicioConsultaMascota {

    private DAOConsultaMascota daoConsulta;

    public ServicioConsultaMascotaImpl(DAOConsultaMascota daoConsulta) {
        this.daoConsulta = daoConsulta;
    }

    @Override
    public List<Mascota> buscarPorRangoFechas(LocalDate fechaDesde, LocalDate fechaHasta)
            throws DAOException, NegocioException {

        if (fechaDesde == null || fechaHasta == null) {
            throw new NegocioException("Las fechas de inicio y fin son obligatorias para la consulta");
        }

        if (fechaDesde.isAfter(fechaHasta)) {
            throw new NegocioException("La fecha inicial no puede ser posterior a la fecha posterior");
        }

        return daoConsulta.buscarPorRangoFechas(fechaDesde, fechaHasta);
    }

    @Override
    public List<Mascota> buscarPorRaza(String raza) throws DAOException, NegocioException {

        if (raza == null || raza.trim().isEmpty()) {
            throw new NegocioException("Especifique una raza válida para realizar la búsqueda");
        }

        return daoConsulta.buscarPorRaza(raza.trim());
    }

    @Override
    public List<Mascota> buscarPorEspecie(String especie) throws DAOException, NegocioException {

        if (especie == null || especie.trim().isEmpty()) {
            throw new NegocioException("Seleccione una especie para realizar la consulta");
        }

        String especieEstandarizada = especie.trim();

        return daoConsulta.buscarPorEspecie(especieEstandarizada);
    }

    @Override
    public List<String> obtenerListaEspecies() throws DAOException {

        return daoConsulta.listarEspecies();
    }

    @Override
    public List<String> obtenerListaRazas() throws DAOException {

        return daoConsulta.listarRazas();
    }

}
