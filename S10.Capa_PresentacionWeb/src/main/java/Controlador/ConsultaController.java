package Controlador;

import Capa_Negocio.Interfaces.ServicioConsultaMascota;
import Capa_Negocio.Impl.ServicioConsultaMascotaImpl;
import Capa_Datos.Impl.DAOConsultaMascotaImpl;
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

@WebServlet(name = "ConsultaController", urlPatterns = {"/ConsultaController"})
public class ConsultaController extends HttpServlet {

    private ServicioConsultaMascota servicioConsulta;

    @Override
    public void init() throws ServletException {
        try {
            DAOConsultaMascotaImpl daoConsulta = new DAOConsultaMascotaImpl();

            this.servicioConsulta = new ServicioConsultaMascotaImpl(daoConsulta);
        } catch (Exception e) {
            getServletContext().log("Error al inicializar servicio de consultas: " + e.getMessage(), e);
            throw new ServletException("Fallo en la configuración", e);
        }
    }

    private void cargarFiltros(HttpServletRequest request) throws ServletException {
        try {
            List<String> listaEspecies = servicioConsulta.obtenerListaEspecies();
            request.setAttribute("listaEspecies", listaEspecies);

            List<String> listaRazas = servicioConsulta.obtenerListaRazas();
            request.setAttribute("listaRazas", listaRazas);

        } catch (DAOException e) {
            request.setAttribute("errorCargaFiltros", "Error al cargar opciones de filtro desde la DB");
            getServletContext().log("Fallo al cargar filtros", e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        cargarFiltros(request);

        request.getRequestDispatcher("consultaMascotas.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        String tipoBusqueda = request.getParameter("tipoBusqueda");
        List<Mascota> listaResultados = null;
        String mensajeError = null;
        String mensajeExito = null;

        try {
            if ("rangoFechas".equals(tipoBusqueda)) {
                listaResultados = buscarPorRangoFechas(request);
                mensajeExito = "Búsqueda por rango de fechas realizada";
            } else if ("raza".equals(tipoBusqueda)) {
                String raza = request.getParameter("razaFiltro");
                listaResultados = servicioConsulta.buscarPorRaza(raza);
                mensajeExito = "Búsqueda por raza realizada";
            } else if ("especie".equals(tipoBusqueda)) {
                String especie = request.getParameter("especieFiltro");
                listaResultados = servicioConsulta.buscarPorEspecie(especie);
                mensajeExito = "Búsqueda por especie realizada";
            } else {
                throw new NegocioException("Seleccione un criterio de búsqueda válido");
            }

            if (listaResultados != null && listaResultados.isEmpty()) {
                mensajeExito = "No se encontraron mascotas que coincidan con el criterio";
            }

            request.setAttribute("resultados", listaResultados);
            request.setAttribute("mensajeExito", mensajeExito);

            cargarFiltros(request);

            request.getRequestDispatcher("consultaMascotas.jsp").forward(request, response);

            return;

        } catch (NegocioException e) {
            mensajeError = "Error de Validación: " + e.getMessage();

            request.setAttribute("mensajeError", mensajeError);

            cargarFiltros(request);

            request.getRequestDispatcher("consultaMascotas.jsp").forward(request, response);

            return;

        } catch (DAOException e) {
            mensajeError = "Error de Sistema (DB) al buscar: " + e.getMessage();

            cargarFiltros(request);

            request.setAttribute("mensajeError", mensajeError);
            request.getRequestDispatcher("consultaMascotas.jsp").forward(request, response);
            return;
        }
    }

    private List<Mascota> buscarPorRangoFechas(HttpServletRequest request)
            throws NegocioException, DAOException {

        String fechaDesdeStr = request.getParameter("fechaDesdeFiltro");
        String fechaHastaStr = request.getParameter("fechaHastaFiltro");

        try {
            if (fechaDesdeStr == null || fechaDesdeStr.isEmpty() || fechaHastaStr == null || fechaHastaStr.isEmpty()) {
                throw new NegocioException("Debe ingresar ambas fechas para la consulta por rango.");
            }

            LocalDate fechaDesde = LocalDate.parse(fechaDesdeStr);
            LocalDate fechaHasta = LocalDate.parse(fechaHastaStr);

            return servicioConsulta.buscarPorRangoFechas(fechaDesde, fechaHasta);

        } catch (DateTimeParseException e) {
            throw new NegocioException("Formato de fecha inválido", e);
        }
    }
}
