const API = "http://localhost:5000/UsuarioEstandar";

const tabla = document.getElementById("tablaUsuariosE");
const form = document.getElementById("formUsuarioEstandar");

// Cargar lista cuando abre la página
document.addEventListener("DOMContentLoaded", loadUsuarios);

// ─────────────────────────────────────────────
// CARGAR LISTA
// ─────────────────────────────────────────────
function loadUsuarios() {
    fetch(`${API}/getAll`)
        .then(r => r.json())
        .then(data => {
            tabla.innerHTML = "";

            data.forEach(u => {
                tabla.innerHTML += `
                    <tr>
                        <td>${u.id}</td>
                        <td>${u.nombreCompleto}</td>
                        <td>${u.email}</td>
                        <td>${u.fechaRegistro}</td>
                        <td>
                            <button onclick="editar(${u.id})">Editar</button>
                            <button onclick="eliminar(${u.id})">Eliminar</button>
                        </td>
                    </tr>
                `;
            });
        });
}

// ─────────────────────────────────────────────
// EDITAR
// ─────────────────────────────────────────────
function editar(id) {
    fetch(`${API}/getUsuarioEstandar/${id}`)
        .then(r => r.json())
        .then(u => {
            document.getElementById("id").value = u.id;
            document.getElementById("nombreCompleto").value = u.nombreCompleto;
            document.getElementById("email").value = u.email;
            document.getElementById("fechaRegistro").value = u.fechaRegistro;
        });
}

// ─────────────────────────────────────────────
// CREAR / UPDATE
// ─────────────────────────────────────────────
form.addEventListener("submit", (e) => {
    e.preventDefault();

    const id = document.getElementById("id").value;

    const payload = {
        nombreCompleto: document.getElementById("nombreCompleto").value,
        email: document.getElementById("email").value,
        fechaRegistro: document.getElementById("fechaRegistro").value
    };

    const url = id
        ? `${API}/updateUsuarioEstandar/${id}`
        : `${API}/postUsuarioEstandar`;

    const method = id ? "PUT" : "POST";

    fetch(url, {
        method,
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(payload)
    })
        .then(r => {
            if (!r.ok) alert("Error en la operación");
            limpiarFormulario();
            loadUsuarios();
        });
});

// ─────────────────────────────────────────────
// ELIMINAR
// ─────────────────────────────────────────────
function eliminar(id) {
    if (!confirm("¿Eliminar usuario?")) return;

    fetch(`${API}/deleteUsuarioEstandar/${id}`, { method: "DELETE" })
        .then(() => loadUsuarios());
}

// ─────────────────────────────────────────────
// LIMPIAR FORMULARIO
// ─────────────────────────────────────────────
function limpiarFormulario() {
    document.getElementById("id").value = "";
    document.getElementById("nombreCompleto").value = "";
    document.getElementById("email").value = "";
    document.getElementById("fechaRegistro").value = "";
}
