package Controlador;

import Capa_Negocio.Interfaces.ServicioMascota;
import Capa_Negocio.Impl.ServicioMascotaImpl;
import Capa_Datos.Impl.DAOLecturaMascotaImpl;
import Capa_Datos.Impl.DAOMantenimientoMascotaImpl;
import Capa_Negocio.Excepciones.NegocioException;
import Capa_Datos.Exceptiones.DAOException;
import Capa_Persistencia.Entidades.Mascota;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

@WebServlet(name = "MascotaController", urlPatterns = {"/MascotaController"})
public class MascotaController extends HttpServlet {

    private ServicioMascota servicioMascota;

    @Override
    public void init() throws ServletException {
        try {
            DAOMantenimientoMascotaImpl daoMantenimiento = new DAOMantenimientoMascotaImpl();
            DAOLecturaMascotaImpl daoLectura = new DAOLecturaMascotaImpl();

            this.servicioMascota = new ServicioMascotaImpl(daoMantenimiento, daoLectura);
        } catch (Exception e) {
            getServletContext().log("Error al inicializar servicio de mantenimiento: " + e.getMessage(), e);
            throw new ServletException("Fallo en la configuración del servicio", e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");
        if (accion == null) {
            accion = "listar";
        }

        switch (accion) {
            case "listar":
                listarMascotas(request, response);
                break;
            case "eliminar":
                eliminarMascota(request, response);
                break;
            case "editar":
                obtenerParaEditar(request, response);
                break;
            default:
                listarMascotas(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        String accion = request.getParameter("accion");

        if ("insertar".equals(accion)) {
            registrarMascota(request, response);
        } else if ("actualizar".equals(accion)) {
            actualizarMascota(request, response);
        } else {
            listarMascotas(request, response);
        }
    }

    private void listarMascotas(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            List<Mascota> lista = servicioMascota.listarTodasMascotas();
            request.setAttribute("mascotas", lista);
        } catch (DAOException e) {
            request.setAttribute("error", "Error de BD al cargar lista: " + e.getMessage());
        }
        request.getRequestDispatcher("mantenimientoMascotas.jsp").forward(request, response);
    }

    private Mascota extraerMascota(HttpServletRequest request) throws NegocioException {
        Mascota m = new Mascota();

        String idStr = request.getParameter("idMascota");
        if (idStr != null && !idStr.trim().isEmpty()) {
            try {
                m.setIdMascota(Integer.parseInt(idStr));
            } catch (NumberFormatException e) {
                throw new NegocioException("El ID de la mascota es inválido");
            }
        }

        m.setNombre(request.getParameter("nombre"));
        m.setEspecie(request.getParameter("especie"));
        m.setRaza(request.getParameter("raza"));
        m.setSexo(request.getParameter("sexo"));
        m.setPropietario(request.getParameter("propietario"));
        m.setHistorial(request.getParameter("historial"));

        try {
            String fechaStr = request.getParameter("fechaNacimiento");

            if (fechaStr != null && !fechaStr.trim().isEmpty()) {
                m.setFechaNacimiento(LocalDate.parse(fechaStr));
            }
        } catch (DateTimeParseException e) {
            throw new NegocioException("Formato de Fecha de Nacimiento incorrecto");
        }

        try {
            String pesoStr = request.getParameter("peso");

            if (pesoStr != null && !pesoStr.trim().isEmpty()) {
                m.setPeso(Double.parseDouble(pesoStr));
            }
        } catch (NumberFormatException e) {
            throw new NegocioException("El Peso debe ser un valor numérico válido");
        }

        return m;
    }

    private void registrarMascota(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            Mascota nuevaMascota = extraerMascota(request);
            servicioMascota.registrarMascota(nuevaMascota);

            request.setAttribute("mensaje", "Mascota registrada exitosamente");
        } catch (NegocioException e) {
            request.setAttribute("error", "Error de validación: " + e.getMessage());
        } catch (DAOException e) {
            request.setAttribute("error", "Error del sistema al registrar: " + e.getMessage());
        }
        listarMascotas(request, response);
    }

    private void actualizarMascota(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            Mascota mascotaActualizada = extraerMascota(request);

            servicioMascota.modificarMascota(mascotaActualizada);
            request.setAttribute("mensaje", "Mascota actualizada exitosamente");
        } catch (NegocioException e) {
            request.setAttribute("error", "Error de validación al actualizar: " + e.getMessage());
        } catch (DAOException e) {
            request.setAttribute("error", "Error del sistema al actualizar: " + e.getMessage());
        }
        listarMascotas(request, response);
    }

    private void eliminarMascota(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int id = Integer.parseInt(request.getParameter("id"));

            servicioMascota.eliminarMascota(id);

            request.setAttribute("mensaje", "Mascota eliminada correctamente.");
        } catch (NumberFormatException | NegocioException e) {
            request.setAttribute("error", "Error al eliminar: ID inválido" + e.getMessage());
        } catch (DAOException e) {
            request.setAttribute("error", "Error del sistema al eliminar: " + e.getMessage());
        }
        listarMascotas(request, response);
    }

    private void obtenerParaEditar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int id = Integer.parseInt(request.getParameter("id"));

            Mascota mascota = servicioMascota.obtenerMascotaPorId(id);

            if (mascota != null) {
                request.setAttribute("mascotaEditar", mascota);
            } else {
                request.setAttribute("error", "Mascota no encontrada");
            }
        } catch (NumberFormatException e) {
            request.setAttribute("error", "ID de mascota inválido");
        } catch (DAOException e) {
            request.setAttribute("error", "Error del sistema al buscar mascota");
        }
        listarMascotas(request, response);
    }
}
