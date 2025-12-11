const API = "http://localhost:5000/UsuarioPremium";

const tabla = document.getElementById("tablaUsuariosPremium");
const form = document.getElementById("formUsuarioPremium");

document.addEventListener("DOMContentLoaded", loadUsuariosPremium);

// ─────────────────────────────────────────────
// CARGAR LISTA
// ─────────────────────────────────────────────
function loadUsuariosPremium() {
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
                        <td>${u.fechaRegistro || "-"}</td>
                        <td>${u.fechaInicio || "-"}</td>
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
    fetch(`${API}/getUsuarioPremium/${id}`)
        .then(r => r.json())
        .then(u => {
            document.getElementById("id").value = u.id;
            document.getElementById("nombreCompleto").value = u.nombreCompleto;
            document.getElementById("email").value = u.email;
            document.getElementById("fechaRegistro").value = u.fechaRegistro;
            document.getElementById("fechaInicio").value = u.fechaInicio;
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
        fechaRegistro: document.getElementById("fechaRegistro").value,
        fechaInicio: document.getElementById("fechaInicio").value
    };

    const url = id
        ? `${API}/updateUsuarioPremium/${id}`
        : `${API}/postUsuarioPremium`;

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
            loadUsuariosPremium();
        });
});

// ─────────────────────────────────────────────
// ELIMINAR
// ─────────────────────────────────────────────
function eliminar(id) {
    if (!confirm("¿Eliminar usuario premium?")) return;

    fetch(`${API}/deleteUsuarioPremium/${id}`, { method: "DELETE" })
        .then(() => loadUsuariosPremium());
}

// ─────────────────────────────────────────────
// LIMPIAR
// ─────────────────────────────────────────────
function limpiarFormulario() {
    document.getElementById("id").value = "";
    document.getElementById("nombreCompleto").value = "";
    document.getElementById("email").value = "";
    document.getElementById("fechaRegistro").value = "";
    document.getElementById("fechaInicio").value = "";
}
