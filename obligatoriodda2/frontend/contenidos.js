const API = "http://localhost:5000/Contenido";

const tabla = document.getElementById("tablaContenidos");
const form = document.getElementById("formContenido");

document.addEventListener("DOMContentLoaded", loadContenidos);

// ─────────────────────────────────────────────
// LISTAR CONTENIDOS
// ─────────────────────────────────────────────
function loadContenidos() {
    fetch(`${API}/getAll`)
        .then(r => r.json())
        .then(data => {
            tabla.innerHTML = "";

            data.forEach(c => {
                tabla.innerHTML += `
                    <tr>
                        <td>${c.id}</td>
                        <td>${c.titulo}</td>
                        <td>${c.categoria?.id || "-"}</td>
                        <td>${c.precio}</td>
                        <td>
                            <button onclick="editar(${c.id})">Editar</button>
                            <button onclick="eliminar(${c.id})">Eliminar</button>
                        </td>
                    </tr>
                `;
            });
        });
}

// ─────────────────────────────────────────────
// EDITAR (cargar datos en el form)
// ─────────────────────────────────────────────
function editar(id) {
    fetch(`${API}/getContenido/${id}`)
        .then(r => r.json())
        .then(c => {
            document.getElementById("id").value = c.id;
            document.getElementById("titulo").value = c.titulo;
            document.getElementById("descripcion").value = c.descripcion;
            document.getElementById("duracion").value = c.duracion;
            document.getElementById("fechaEstreno").value = c.fechaEstreno.split("T")[0];
            document.getElementById("precio").value = c.precio;
            document.getElementById("categoriaId").value = c.categoria?.id || "";
            document.getElementById("imagen").value = c.imagen;
            document.getElementById("exclusivo").checked = c.exclusivo;
        });
}

// ─────────────────────────────────────────────
// CREAR / UPDATE
// ─────────────────────────────────────────────
form.addEventListener("submit", (e) => {
    e.preventDefault();

    const id = document.getElementById("id").value;

    const payload = {
        titulo: document.getElementById("titulo").value,
        descripcion: document.getElementById("descripcion").value,
        duracion: Number(document.getElementById("duracion").value),
        fechaEstreno: document.getElementById("fechaEstreno").value,
        precio: Number(document.getElementById("precio").value),
        imagen: document.getElementById("imagen").value,
        exclusivo: document.getElementById("exclusivo").checked,
        categoria: { id: Number(document.getElementById("categoriaId").value) }
    };

    const url = id
        ? `${API}/updateContenido/${id}`
        : `${API}/postContenido`;

    const method = id ? "PUT" : "POST";

    fetch(url, {
        method,
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(payload)
    })
        .then(r => {
            if (!r.ok) alert("Error en la operación");
            limpiarFormulario();
            loadContenidos();
        });
});

// ─────────────────────────────────────────────
// ELIMINAR
// ─────────────────────────────────────────────
function eliminar(id) {
    if (!confirm("¿Eliminar contenido?")) return;

    fetch(`${API}/deleteContenido/${id}`, { method: "DELETE" })
        .then(() => loadContenidos());
}

// ─────────────────────────────────────────────
// LIMPIAR FORMULARIO
// ─────────────────────────────────────────────
function limpiarFormulario() {
    document.getElementById("id").value = "";
    document.getElementById("titulo").value = "";
    document.getElementById("descripcion").value = "";
    document.getElementById("duracion").value = "";
    document.getElementById("fechaEstreno").value = "";
    document.getElementById("precio").value = "";
    document.getElementById("categoriaId").value = "";
    document.getElementById("imagen").value = "";
    document.getElementById("exclusivo").checked = false;
}

