package Capa_Datos.Interfaces;

import Capa_Persistencia.Entidades.Mascota;
import Capa_Datos.Exceptiones.DAOException;
import java.util.List;

public interface DAOLecturaMascota {
    
    List<Mascota> listarTodas() throws DAOException;

    Mascota obtenerMascotaPorId(int idMascota) throws DAOException;
    
}
