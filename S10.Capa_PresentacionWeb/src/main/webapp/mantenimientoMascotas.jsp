<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="jakarta.tags.core" prefix="c" %>
<%@taglib uri="jakarta.tags.fmt" prefix="fmt" %>

<!DOCTYPE html>
<html lang="es">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Mantenimiento de Mascotas (Bootstrap)</title>

        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

    </head>
    <body>

        <div class="container mt-4"> <h1 class="mb-4">Gestión de Mascotas (CRUD)</h1>
            <hr>

            <c:if test="${not empty requestScope.error}">
                <div class="alert alert-danger" role="alert">
                    <strong>ERROR:</strong> ${requestScope.error}
                </div>
            </c:if>
            <c:if test="${not empty requestScope.mensaje}">
                <div class="alert alert-success" role="alert">
                    <strong>ÉXITO:</strong> ${requestScope.mensaje}
                </div>
            </c:if>

            <h2 class="mt-4 mb-3">Lista de Mascotas Registradas</h2>

            <c:choose>
                <c:when test="${not empty requestScope.mascotas}">
                    <table class="table table-striped table-hover">
                        <thead class="table-dark">
                            <tr>
                                <th>ID</th>
                                <th>Nombre</th>
                                <th>Especie</th>
                                <th>Raza</th>
                                <th>Propietario</th>
                                <th>ACCIONES</th>
                            </tr>
                        </thead>
                        <tbody>
                        <c:forEach var="mascota" items="${requestScope.mascotas}">
                            <tr>
                                <td>${mascota.idMascota}</td>
                                <td>${mascota.nombre}</td>
                                <td>${mascota.especie}</td>
                                <td>${mascota.raza}</td>
                                <td>${mascota.propietario}</td>
                                <td class="d-flex gap-2">
                                    <a href="MascotaController?accion=editar&id=${mascota.idMascota}">
                                        <button type="button" class="btn btn-sm btn-info">Ver / Editar</button>
                                    </a>

                                    <a href="MascotaController?accion=eliminar&id=${mascota.idMascota}" 
                                       onclick="return confirm('¿Confirma que desea eliminar a ${mascota.nombre}?');">
                                        <button type="button" class="btn btn-sm btn-danger">Eliminar</button>
                                    </a>
                                </td>
                            </tr>
                        </c:forEach>
                        </tbody>
                    </table>
                </c:when>
                <c:otherwise>
                    <p class="alert alert-info">No hay mascotas registradas en la base de datos.</p>
                </c:otherwise>
            </c:choose>

            <hr class="my-4">

            <div class="card shadow-sm mb-5"> <div class="card-header bg-light">
                    <h2 class="h5 mb-0 text-secondary"><c:out value="${empty requestScope.mascotaEditar ? 'Registrar Nueva Mascota' : 'Editar Mascota (ID: '.concat(requestScope.mascotaEditar.idMascota).concat(')')}"/></h2>
                </div>

                <div class="card-body">

                    <c:set var="accionCRUD" value="${empty requestScope.mascotaEditar ? 'insertar' : 'actualizar'}"/>
                    <c:set var="m" value="${not empty requestScope.mascotaEditar ? requestScope.mascotaEditar : null}"/>

                    <form action="MascotaController" method="POST" class="needs-validation" novalidate>

                        <input type="hidden" name="accion" value="${accionCRUD}">
                        <input type="hidden" name="idMascota" value="${m.idMascota}">

                        <div class="row g-3">

                            <div class="col-md-6">
                                <label for="nombre" class="form-label">Nombre:</label>
                                <input type="text" id="nombre" name="nombre" class="form-control" value="${m.nombre}" required>
                            </div>

                            <div class="col-md-6">
                                <label for="propietario" class="form-label">Propietario:</label>
                                <input type="text" id="propietario" name="propietario" class="form-control" value="${m.propietario}" required>
                            </div>

                            <div class="col-md-3">
                                <label for="especie" class="form-label">Especie:</label>
                                <input type="text" id="especie" name="especie" class="form-control" value="${m.especie}" required>
                            </div>

                            <div class="col-md-3">
                                <label for="raza" class="form-label">Raza:</label>
                                <input type="text" id="raza" name="raza" class="form-control" value="${m.raza}">
                            </div>

                            <div class="col-md-3">
                                <label for="sexo" class="form-label">Sexo (M/H):</label>
                                <input type="text" id="sexo" name="sexo" class="form-control" value="${m.sexo}" maxlength="1">
                            </div>

                            <div class="col-md-3">
                                <label for="peso" class="form-label">Peso (Kg):</label>
                                <input type="number" step="0.01" id="peso" name="peso" class="form-control" value="${m.peso}">
                            </div>

                            <div class="col-md-6">
                                <label for="fechaNacimiento" class="form-label">F. Nacimiento (AAAA-MM-DD):</label>
                                <input type="date" id="fechaNacimiento" name="fechaNacimiento" class="form-control" value="${m.fechaNacimiento}" required>
                            </div>

                            <div class="col-12">
                                <label for="historial" class="form-label">Historial:</label>
                                <textarea id="historial" name="historial" rows="3" class="form-control">${m.historial}</textarea>
                            </div>
                        </div>

                        <div class="mt-4"> <button type="submit" class="btn btn-primary me-2">
                                <c:out value="${empty requestScope.mascotaEditar ? 'Registrar Mascota' : 'Guardar Cambios'}"/>
                            </button>

                            <c:if test="${not empty requestScope.mascotaEditar}">
                                <a href="MascotaController?accion=listar" class="btn btn-secondary">Cancelar Edición</a>
                            </c:if>
                        </div>
                    </form>
                </div>
            </div>
            <div class="mt-4 pb-5">
                <a href="index.html" class="btn btn-outline-secondary">Volver al Menú Principal</a>
            </div>

        </div>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
    </body>
</html>