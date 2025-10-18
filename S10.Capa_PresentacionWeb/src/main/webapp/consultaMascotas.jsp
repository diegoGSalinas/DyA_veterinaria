<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="jakarta.tags.core" prefix="c" %>
<%@taglib uri="jakarta.tags.fmt" prefix="fmt" %>

<!DOCTYPE html>
<html lang="es">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Consultas y Búsqueda de Mascotas</title>

        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    </head>
    <body class="bg-light">

        <div class="container mt-4 mb-5"> <h1 class="mb-4">Búsqueda de Mascotas por Criterios</h1>
            <hr class="mb-4">

            <c:if test="${not empty requestScope.mensajeError}">
                <div class="alert alert-danger" role="alert">
                    <strong>ERROR:</strong> ${requestScope.mensajeError}
                </div>
            </c:if>
            <c:if test="${not empty requestScope.mensajeExito}">
                <div class="alert alert-success" role="alert">
                    <strong>INFORMACIÓN:</strong> ${requestScope.mensajeExito}
                </div>
            </c:if>
            <br>

            <h2 class="h4 mb-3 text-secondary">Filtros Disponibles</h2>

            <div class="row g-3 filtros-container"> <div class="col-md-4">
                    <div class="card shadow-sm h-100"> <div class="card-header bg-warning text-dark">Filtro por Rango de Fechas</div>
                        <div class="card-body">
                            <form action="${pageContext.request.contextPath}/ConsultaController" method="POST">
                                <input type="hidden" name="tipoBusqueda" value="rangoFechas">

                                <div class="mb-3">
                                    <label for="fechaDesdeFiltro" class="form-label">Desde (Fecha de Nacimiento):</label>
                                    <input type="date" id="fechaDesdeFiltro" name="fechaDesdeFiltro" class="form-control" value="${param.fechaDesdeFiltro}" required>
                                </div>

                                <div class="mb-3">
                                    <label for="fechaHastaFiltro" class="form-label">Hasta (Fecha de Nacimiento):</label>
                                    <input type="date" id="fechaHastaFiltro" name="fechaHastaFiltro" class="form-control" value="${param.fechaHastaFiltro}" required>
                                </div>

                                <button type="submit" class="btn btn-warning w-100">Buscar por Fechas</button>
                            </form>
                        </div>
                    </div>
                </div>

                <div class="col-md-4">
                    <div class="card shadow-sm h-100">
                        <div class="card-header bg-info text-dark">Filtro por Raza</div>
                        <div class="card-body">
                            <form action="${pageContext.request.contextPath}/ConsultaController" method="POST">
                                <input type="hidden" name="tipoBusqueda" value="raza">

                                <div class="mb-3">
                                    <label for="razaFiltro" class="form-label">Raza:</label>
                                    <select id="razaFiltro" name="razaFiltro" class="form-select" required>
                                        <option value="">-- Seleccionar --</option>

                                        <c:forEach var="raza" items="${requestScope.listaRazas}">
                                            <option value="${raza}" ${param.razaFiltro == raza ? 'selected' : ''}>
                                            <c:out value="${raza}"/>
                                            </option>
                                        </c:forEach>

                                    </select>
                                </div>

                                <button type="submit" class="btn btn-info w-100 mt-4">Buscar por Raza</button>
                            </form>
                        </div>
                    </div>
                </div>

                <div class="col-md-4">
                    <div class="card shadow-sm h-100">
                        <div class="card-header bg-success text-white">Filtro por Especie</div>
                        <div class="card-body">
                            <form action="${pageContext.request.contextPath}/ConsultaController" method="POST">
                                <input type="hidden" name="tipoBusqueda" value="especie">

                                <div class="mb-3">
                                    <label for="especieFiltro" class="form-label">Especie:</label>
                                    <select id="especieFiltro" name="especieFiltro" class="form-select" required>
                                        <option value="">-- Seleccionar --</option>
                                        <c:forEach var="esp" items="${requestScope.listaEspecies}">
                                            <option value="${esp}" ${param.especieFiltro == esp ? 'selected' : ''}>
                                            <c:out value="${esp}"/>
                                            </option>
                                        </c:forEach>
                                    </select>
                                </div>

                                <button type="submit" class="btn btn-success w-100 mt-4">Buscar por Especie</button>
                            </form>
                        </div>
                    </div>
                </div>
            </div>

            <hr class="my-5">

            <h2 class="h4 mb-3 text-secondary">Resultados de la Consulta</h2>

            <c:choose>
                <c:when test="${not empty requestScope.resultados}">
                    <p class="text-muted">Se encontraron <span class="badge bg-primary fs-6"><c:out value="${requestScope.resultados.size()}"/></span> mascotas.</p>

                    <table class="table table-striped table-bordered table-hover">
                        <thead class="table-dark">
                            <tr>
                                <th>ID</th>
                                <th>Nombre</th>
                                <th>Especie</th>
                                <th>Raza</th>
                                <th>Fecha Nac.</th>
                                <th>Peso</th>
                                <th>Propietario</th>
                                <th>Historial</th>
                            </tr>
                        </thead>
                        <tbody>
                        <c:forEach var="mascota" items="${requestScope.resultados}">
                            <tr>
                                <td>${mascota.idMascota}</td>
                                <td>${mascota.nombre}</td>
                                <td>${mascota.especie}</td>
                                <td>${mascota.raza}</td>
                                <td>${mascota.fechaNacimiento}</td>
                                <td><fmt:formatNumber value="${mascota.peso}" pattern="0.00"/> Kg</td>
                            <td>${mascota.propietario}</td>
                            <td>${mascota.historial}</td>
                            </tr>
                        </c:forEach>
                        </tbody>
                    </table>
                </c:when>
                <c:otherwise>
                    <p class="alert alert-info">Use los filtros de arriba para iniciar una búsqueda. Los resultados aparecerán aquí.</p>
                </c:otherwise>
            </c:choose>

            <br>
            <div class="mt-4 pb-5">
                <a href="index.html" class="btn btn-outline-secondary">Volver al Menú Principal</a>
            </div>
        </div>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

    </body>
</html>