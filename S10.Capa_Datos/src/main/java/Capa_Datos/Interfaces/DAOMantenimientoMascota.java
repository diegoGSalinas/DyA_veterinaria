package Capa_Datos.Interfaces;

import Capa_Datos.Exceptiones.DAOException;
import Capa_Persistencia.Entidades.*;

public interface DAOMantenimientoMascota {

    void insertar(Mascota mascota) throws DAOException;

    void actualizar(Mascota mascota) throws DAOException;

    void eliminar(int idMascota) throws DAOException;

}
