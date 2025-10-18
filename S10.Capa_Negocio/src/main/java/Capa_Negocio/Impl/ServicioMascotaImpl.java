package Capa_Negocio.Impl;

import Capa_Datos.Exceptiones.DAOException;
import Capa_Negocio.Excepciones.NegocioException;
import Capa_Negocio.Interfaces.ServicioMascota;
import Capa_Persistencia.Entidades.Mascota;
import Capa_Datos.Interfaces.DAOLecturaMascota;
import Capa_Datos.Interfaces.DAOMantenimientoMascota;
import java.util.List;
import java.time.LocalDate;

public class ServicioMascotaImpl implements ServicioMascota {

    private DAOMantenimientoMascota daoMantenimiento;
    private DAOLecturaMascota daoLectura;

    public ServicioMascotaImpl(DAOMantenimientoMascota daoMantenimiento, DAOLecturaMascota daoLectura) {
        this.daoMantenimiento = daoMantenimiento;
        this.daoLectura = daoLectura;
    }

    private void validarMascota(Mascota m) throws NegocioException {
        if (m == null) {
            throw new NegocioException("Los datos de la mascota son nulos");
        }
        if (m.getNombre() == null || m.getNombre().trim().isEmpty()) {
            throw new NegocioException("El nombre de la mascota es obligatorio");
        }
        if (m.getEspecie() == null || m.getEspecie().trim().isEmpty()) {
            throw new NegocioException("La especie de la mascota es obligatoria");
        }
        if (m.getFechaNacimiento() == null || m.getFechaNacimiento().isAfter(LocalDate.now())) {
            throw new NegocioException("La fecha de nacimiento es obligatoria y no puede ser futura");
        }
        if (m.getPeso() <= 0) {
            throw new NegocioException("El peso debe ser un valor positivo");
        }
        if (m.getPropietario() == null || m.getPropietario().trim().isEmpty()) {
            throw new NegocioException("El nombre del propietario es obligatorio");
        }
    }

    @Override
    public void registrarMascota(Mascota m) throws DAOException, NegocioException {
        validarMascota(m);

        daoMantenimiento.insertar(m);
    }

    @Override
    public void modificarMascota(Mascota m) throws DAOException, NegocioException {
        validarMascota(m);

        if (m.getIdMascota() <= 0) {
            throw new NegocioException("El ID de la mascota no puede modificarse");
        }

        Mascota mascotaExistente = daoLectura.obtenerMascotaPorId(m.getIdMascota());
        if (mascotaExistente == null) {
            throw new NegocioException("No se encontró la mascota con ID " + m.getIdMascota() + " para modificar");
        }

        daoMantenimiento.actualizar(m);
    }

    @Override
    public void eliminarMascota(int id) throws DAOException, NegocioException {
        if (id <= 0) {
            throw new NegocioException("El ID proporcionado para la eliminación es inválido");
        }

        Mascota mascotaExistente = daoLectura.obtenerMascotaPorId(id);
        if (mascotaExistente == null) {
            throw new NegocioException("La mascota con ID " + id + " no existe y no puede ser eliminada");
        }

        daoMantenimiento.eliminar(id);
    }

    @Override
    public List<Mascota> listarTodasMascotas() throws DAOException {

        return daoLectura.listarTodas();
    }

    @Override
    public Mascota obtenerMascotaPorId(int id) throws DAOException {

        return daoLectura.obtenerMascotaPorId(id);
    }

}
