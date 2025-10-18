package Capa_Negocio.Interfaces;

import Capa_Persistencia.Entidades.Mascota;
import Capa_Datos.Exceptiones.DAOException;
import Capa_Negocio.Excepciones.NegocioException;
import java.util.List;
import java.time.LocalDate;

public interface ServicioConsultaMascota {

    List<Mascota> buscarPorRangoFechas(LocalDate fechaDesde, LocalDate fechaHasta)
            throws DAOException, NegocioException;

    List<Mascota> buscarPorRaza(String raza)
            throws DAOException, NegocioException;

    List<Mascota> buscarPorEspecie(String especie)
            throws DAOException, NegocioException;

    List<String> obtenerListaEspecies() throws DAOException;

    List<String> obtenerListaRazas() throws DAOException;
}
