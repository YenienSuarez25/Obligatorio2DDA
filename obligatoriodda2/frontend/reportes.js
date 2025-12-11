const API = "http://localhost:5000/Reporte";

// ────────────────────────────────
// a. Contenidos con más de N reproducciones
// ────────────────────────────────
function listarContConNReprod() {
    fetch(`${API}/ContConNReprod`)
        .then(r => r.json())
        .then(data => {
            const tabla = document.getElementById("tablaContReprod");
            tabla.innerHTML = "";
            data.forEach(c => {
                tabla.innerHTML += `
                    <tr>
                        <td>${c.contenido.titulo}</td>
                        <td>${c.cantReprod}</td>
                    </tr>
                `;
            });
        });
}

// ────────────────────────────────
// b. Usuarios por fecha de registro
// ────────────────────────────────
function listarUsuariosXFecha() {
    const fecha = document.getElementById("fechaUsuarios").value;
    if (!fecha) return alert("Ingrese una fecha");

    fetch(`${API}/UsuariosXFechaReg?fecha=${fecha}`)
        .then(r => r.json())
        .then(data => {
            const tabla = document.getElementById("tablaUsuariosFecha");
            tabla.innerHTML = "";
            data.forEach(u => {
                tabla.innerHTML += `
                    <tr>
                        <td>${u.id}</td>
                        <td>${u.nombreCompleto}</td>
                        <td>${u.email}</td>
                        <td>${u.tipo || (u instanceof Object ? "Usuario" : "")}</td>
                        <td>${u.fechaRegistro}</td>
                    </tr>
                `;
            });
        });
}

// ────────────────────────────────
// c. Reproducciones por usuario
// ────────────────────────────────
function listarReproduccionesXUsuario() {
    const idUsuario = document.getElementById("idUsuarioRepro").value;
    if (!idUsuario) return alert("Ingrese un ID de usuario");

    fetch(`${API}/ReproduccionesXUsuario?idUsuario=${idUsuario}`)
        .then(r => r.json())
        .then(data => {
            const tabla = document.getElementById("tablaReproUsuario");
            tabla.innerHTML = "";
            data.forEach(r => {
                tabla.innerHTML += `
                    <tr>
                        <td>${r.id}</td>
                        <td>${r.contenido.titulo}</td>
                        <td>${r.duracionReproducida}</td>
                        <td>${r.calificacion}</td>
                        <td>${r.fechaHora}</td>
                    </tr>
                `;
            });
        });
}

// ────────────────────────────────
// d. Promedio calificación
// ────────────────────────────────
function calcularPromedio() {
    const idContenido = document.getElementById("idContenidoPromedio").value;
    if (!idContenido) return alert("Ingrese un ID de contenido");

    fetch(`${API}/PromedioCalificacion?idContenido=${idContenido}`)
        .then(r => r.json())
        .then(data => {
            document.getElementById("resultadoPromedio").innerText =
                `Promedio: ${data.promedio || data.promedioCalificacion || 0}`;
        });
}

// ────────────────────────────────
// e. Contenidos por fecha
// ────────────────────────────────
function listarContenidosXFecha() {
    const fecha = document.getElementById("fechaContenidos").value;
    if (!fecha) return alert("Ingrese una fecha");

    fetch(`${API}/ContenidosPorFecha?fecha=${fecha}`)
        .then(r => r.json())
        .then(data => {
            const tabla = document.getElementById("tablaContXFecha");
            tabla.innerHTML = "";
            data.forEach(c => {
                tabla.innerHTML += `
                    <tr>
                        <td>${c.titulo}</td>
                        <td>${c.fecha}</td>
                    </tr>
                `;
            });
        });
}
