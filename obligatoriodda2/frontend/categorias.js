const API = "http://localhost:5000/Categoria";

const tabla = document.getElementById("tablaCategorias");
const form = document.getElementById("formCategoria");

document.addEventListener("DOMContentLoaded", loadCategorias);

// ─────────────────────────────────────────────
// CARGAR LISTA
// ─────────────────────────────────────────────
function loadCategorias() {
    fetch(`${API}/getAll`)
        .then(r => r.json())
        .then(data => {
            tabla.innerHTML = "";

            data.forEach(cat => {
                tabla.innerHTML += `
                    <tr>
                        <td>${cat.id}</td>
                        <td>${cat.nombre}</td>
                        <td>
                            <button onclick="editar(${cat.id})">Editar</button>
                            <button onclick="eliminar(${cat.id})">Eliminar</button>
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
    fetch(`${API}/getCategoria/${id}`)
        .then(r => r.json())
        .then(cat => {
            document.getElementById("id").value = cat.id;
            document.getElementById("nombre").value = cat.nombre;
        });
}

// ─────────────────────────────────────────────
// CREAR / UPDATE
// ─────────────────────────────────────────────
form.addEventListener("submit", (e) => {
    e.preventDefault();

    const id = document.getElementById("id").value;
    const nombre = document.getElementById("nombre").value;

    const payload = { nombre };

    const url = id
        ? `${API}/updateCategoria/${id}`
        : `${API}/postCategoria`;

    const method = id ? "PUT" : "POST";

    fetch(url, {
        method,
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(payload)
    })
        .then(r => {
            if (!r.ok) alert("Error en la operación");
            limpiarFormulario();
            loadCategorias();
        });
});

// ─────────────────────────────────────────────
// ELIMINAR
// ─────────────────────────────────────────────
function eliminar(id) {
    if (!confirm("¿Eliminar categoría?")) return;

    fetch(`${API}/deleteCategoria/${id}`, { method: "DELETE" })
        .then(() => loadCategorias());
}

// ─────────────────────────────────────────────
// LIMPIAR
// ─────────────────────────────────────────────
function limpiarFormulario() {
    document.getElementById("id").value = "";
    document.getElementById("nombre").value = "";
}
