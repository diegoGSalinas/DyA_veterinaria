package Capa_Negocio.Interfaces;

import Capa_Datos.Exceptiones.DAOException;
import Capa_Persistencia.Entidades.Mascota;
import Capa_Negocio.Excepciones.NegocioException;
import java.util.List;

public interface ServicioMascota {

    void registrarMascota(Mascota m) throws DAOException, NegocioException;

    void modificarMascota(Mascota m) throws DAOException, NegocioException;

    void eliminarMascota(int id) throws DAOException, NegocioException;

    List<Mascota> listarTodasMascotas() throws DAOException;

    Mascota obtenerMascotaPorId(int id) throws DAOException;

}
