package Capa_Datos.Interfaces;

import Capa_Persistencia.Entidades.Mascota;
import Capa_Datos.Exceptiones.DAOException;
import java.time.LocalDate;
import java.util.List;

public interface DAOConsultaMascota {

    List<Mascota> buscarPorRangoFechas(LocalDate fechaDesde, LocalDate fechaHasta) throws DAOException;

    List<Mascota> buscarPorRaza(String raza) throws DAOException;

    List<Mascota> buscarPorEspecie(String especie) throws DAOException;

    List<String> listarEspecies() throws DAOException;
    
    List<String> listarRazas() throws DAOException;
}
