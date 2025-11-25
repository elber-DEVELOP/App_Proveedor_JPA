<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%
    // Redirigir automáticamente al servlet para cargar los proveedores
    if (request.getAttribute("proveedores") == null) {
        request.getRequestDispatcher("/proveedor?action=listar").forward(request, response);
        return;
    }
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Gestión de Proveedores - Sabor Paisa</title>
    <link rel="stylesheet" href="css/styles.css">
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600;700&display=swap" rel="stylesheet">
</head>
<body>
    <div class="container">
        <!-- Header -->
        <header class="header">
            <div class="header-content">
                <div class="logo-section">
                    <div class="logo-icon">🍽️</div>
                    <div>
                        <h1>Sabor Paisa</h1>
                        <p class="subtitle">Sistema de Gestión de Proveedores</p>
                    </div>
                </div>
                <div class="stats">
                    <div class="stat-item">
                        <span class="stat-number">${totalProveedores != null ? totalProveedores : 0}</span>
                        <span class="stat-label">Proveedores</span>
                    </div>
                </div>
            </div>
        </header>

        <!-- Mensajes de Alerta -->
        <c:if test="${not empty success}">
            <div class="alert alert-success">
                <span class="alert-icon">✓</span>
                <span>${success}</span>
            </div>
        </c:if>

        <c:if test="${not empty error}">
            <div class="alert alert-error">
                <span class="alert-icon">⚠</span>
                <span>${error}</span>
            </div>
        </c:if>

        <div class="main-content">
            <!-- Panel Lateral: Formulario -->
            <aside class="sidebar">
                <div class="form-card">
                    <h2 class="form-title">
                        <c:choose>
                            <c:when test="${not empty proveedorEditar}">
                                ✏️ Editar Proveedor
                            </c:when>
                            <c:otherwise>
                                ➕ Nuevo Proveedor
                            </c:otherwise>
                        </c:choose>
                    </h2>

                    <form action="proveedor" method="post" class="form" id="formProveedor">
                        <c:choose>
                            <c:when test="${not empty proveedorEditar}">
                                <input type="hidden" name="action" value="actualizar">
                                <input type="hidden" name="id" value="${proveedorEditar.idProveedor}">
                            </c:when>
                            <c:otherwise>
                                <input type="hidden" name="action" value="crear">
                            </c:otherwise>
                        </c:choose>

                        <div class="form-group">
                            <label for="nombre" class="form-label">Nombre del Proveedor *</label>
                            <input type="text" 
                                   id="nombre" 
                                   name="nombre" 
                                   class="form-input" 
                                   placeholder="Ej: DistriCarne S.A."
                                   value="${proveedorEditar.nombre}"
                                   required
                                   maxlength="100">
                        </div>

                        <div class="form-group">
                            <label for="nit" class="form-label">NIT</label>
                            <input type="text" 
                                   id="nit" 
                                   name="nit" 
                                   class="form-input" 
                                   placeholder="Ej: 900123456-1"
                                   value="${proveedorEditar.nit}"
                                   maxlength="20">
                        </div>

                        <div class="form-group">
                            <label for="telefono" class="form-label">Teléfono</label>
                            <input type="tel" 
                                   id="telefono" 
                                   name="telefono" 
                                   class="form-input" 
                                   placeholder="Ej: 6045551234"
                                   value="${proveedorEditar.telefono}"
                                   maxlength="15">
                        </div>

                        <div class="form-group">
                            <label for="direccion" class="form-label">Dirección</label>
                            <textarea id="direccion" 
                                      name="direccion" 
                                      class="form-input form-textarea" 
                                      placeholder="Ej: Calle 10 #25-30, Medellín"
                                      rows="3"
                                      maxlength="150">${proveedorEditar.direccion}</textarea>
                        </div>

                        <div class="form-actions">
                            <button type="submit" class="btn btn-primary">
                                <c:choose>
                                    <c:when test="${not empty proveedorEditar}">
                                        💾 Actualizar Proveedor
                                    </c:when>
                                    <c:otherwise>
                                        ➕ Crear Proveedor
                                    </c:otherwise>
                                </c:choose>
                            </button>

                            <c:if test="${not empty proveedorEditar}">
                                <a href="proveedor?action=listar" class="btn btn-secondary">
                                    ✖ Cancelar
                                </a>
                            </c:if>
                        </div>

                        <p class="form-note">* Campos obligatorios</p>
                    </form>
                </div>

                <!-- Panel de Búsqueda -->
                <div class="search-card">
                    <h3 class="search-title">🔍 Buscar Proveedor</h3>
                    <form action="proveedor" method="get" class="search-form">
                        <input type="hidden" name="action" value="buscar">
                        <div class="search-group">
                            <input type="text" 
                                   name="termino" 
                                   class="search-input" 
                                   placeholder="Buscar por nombre..."
                                   value="${terminoBusqueda}">
                            <button type="submit" class="btn-search">Buscar</button>
                        </div>
                    </form>
                    <c:if test="${not empty terminoBusqueda}">
                        <a href="proveedor?action=listar" class="btn-clear">Ver todos</a>
                    </c:if>
                </div>
            </aside>

            <!-- Panel Principal: Tabla de Proveedores -->
            <main class="content">
                <div class="table-card">
                    <div class="table-header">
                        <h2>📋 Lista de Proveedores</h2>
                        <c:if test="${not empty terminoBusqueda}">
                            <p class="search-info">Resultados para: "${terminoBusqueda}"</p>
                        </c:if>
                    </div>

                    <c:choose>
                        <c:when test="${empty proveedores}">
                            <div class="empty-state">
                                <div class="empty-icon">📦</div>
                                <h3>No hay proveedores registrados</h3>
                                <p>Comienza agregando tu primer proveedor usando el formulario</p>
                            </div>
                        </c:when>
                        <c:otherwise>
                            <div class="table-responsive">
                                <table class="table">
                                    <thead>
                                        <tr>
                                            <th>ID</th>
                                            <th>Nombre</th>
                                            <th>NIT</th>
                                            <th>Teléfono</th>
                                            <th>Dirección</th>
                                            <th>Acciones</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <c:forEach var="proveedor" items="${proveedores}">
                                            <tr>
                                                <td><span class="badge">${proveedor.idProveedor}</span></td>
                                                <td><strong>${proveedor.nombre}</strong></td>
                                                <td>${proveedor.nit != null ? proveedor.nit : '—'}</td>
                                                <td>${proveedor.telefono != null ? proveedor.telefono : '—'}</td>
                                                <td class="direccion-cell">${proveedor.direccion != null ? proveedor.direccion : '—'}</td>
                                                <td>
                                                    <div class="action-buttons">
                                                        <a href="proveedor?action=editar&id=${proveedor.idProveedor}" 
                                                           class="btn-icon btn-edit" 
                                                           title="Editar">
                                                            ✏️
                                                        </a>
                                                        <a href="proveedor?action=eliminar&id=${proveedor.idProveedor}" 
                                                           class="btn-icon btn-delete" 
                                                           title="Eliminar"
                                                           onclick="return confirm('¿Está seguro de eliminar el proveedor ${proveedor.nombre}?');">
                                                            🗑️
                                                        </a>
                                                    </div>
                                                </td>
                                            </tr>
                                        </c:forEach>
                                    </tbody>
                                </table>
                            </div>
                        </c:otherwise>
                    </c:choose>
                </div>
            </main>
        </div>

        <!-- Footer -->
        <footer class="footer">
            <p>&copy; 2025 Sabor Paisa | Sistema de Gestión con JPA | Desarrollado con Java EE</p>
        </footer>
    </div>

    <script>
        // Auto-ocultar mensajes después de 5 segundos
        setTimeout(function() {
            const alerts = document.querySelectorAll('.alert');
            alerts.forEach(alert => {
                alert.style.opacity = '0';
                setTimeout(() => alert.remove(), 300);
            });
        }, 5000);

        // Validación del formulario
        document.getElementById('formProveedor').addEventListener('submit', function(e) {
            const nombre = document.getElementById('nombre').value.trim();
            if (nombre === '') {
                e.preventDefault();
                alert('El nombre del proveedor es obligatorio');
                return false;
            }
        });
    </script>
</body>
</html>
