const API = "http://localhost:5000/Reproduccion";

const tabla = document.getElementById("tablaReproducciones");
const form = document.getElementById("formReproduccion");

document.addEventListener("DOMContentLoaded", loadReproducciones);

// ────────────────────────────────
// CARGAR LISTA
// ────────────────────────────────
function loadReproducciones() {
    fetch(`${API}/getAll`)
        .then(r => r.json())
        .then(data => {
            tabla.innerHTML = "";

            data.forEach(r => {
                tabla.innerHTML += `
                    <tr>
                        <td>${r.id}</td>
                        <td>${r.usuario?.id || "-"}</td>
                        <td>${r.contenido?.id || "-"}</td>
                        <td>${r.duracionReproducida || "-"}</td>
                        <td>${r.calificacion || "-"}</td>
                        <td>${r.fechaHora || "-"}</td>
                        <td>
                            <button onclick="editar(${r.id})">Editar</button>
                            <button onclick="eliminar(${r.id})">Eliminar</button>
                        </td>
                    </tr>
                `;
            });
        });
}

// ────────────────────────────────
// EDITAR
// ────────────────────────────────
function editar(id) {
    fetch(`${API}/getReproduccion/${id}`)
        .then(r => r.json())
        .then(r => {
            document.getElementById("id").value = r.id;
            document.getElementById("usuarioId").value = r.usuario?.id || "";
            document.getElementById("contenidoId").value = r.contenido?.id || "";
            document.getElementById("duracionReproducida").value = r.duracionReproducida || "";
            document.getElementById("calificacion").value = r.calificacion || "";
            document.getElementById("fechaHora").value = r.fechaHora || "";
        });
}

// ────────────────────────────────
// CREAR / ACTUALIZAR
// ────────────────────────────────
form.addEventListener("submit", (e) => {
    e.preventDefault();

    const id = document.getElementById("id").value;

    const payload = {
        usuarioId: parseInt(document.getElementById("usuarioId").value),
        contenidoId: parseInt(document.getElementById("contenidoId").value),
        duracionReproducida: parseInt(document.getElementById("duracionReproducida").value),
        calificacion: parseInt(document.getElementById("calificacion").value),
        fechaHora: document.getElementById("fechaHora").value
    };

    const url = id
        ? `${API}/updateReproduccion/${id}`
        : `${API}/postReproduccion`;

    const method = id ? "PUT" : "POST";

    fetch(url, {
        method,
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(payload)
    })
        .then(r => {
            if (!r.ok) {
                alert("Error en la operación");
                return;
            }
            limpiarFormulario();
            loadReproducciones();
        });
});

// ────────────────────────────────
// ELIMINAR
// ────────────────────────────────
function eliminar(id) {
    if (!confirm("¿Eliminar reproducción?")) return;

    fetch(`${API}/deleteReproduccion/${id}`, { method: "DELETE" })
        .then(() => loadReproducciones());
}

// ────────────────────────────────
// LIMPIAR FORMULARIO
// ────────────────────────────────
function limpiarFormulario() {
    document.getElementById("id").value = "";
    document.getElementById("usuarioId").value = "";
    document.getElementById("contenidoId").value = "";
    document.getElementById("duracionReproducida").value = "";
    document.getElementById("calificacion").value = "";
    document.getElementById("fechaHora").value = "";
}
