
function toggleDetalles(boton) {
    // Busca el div padre del botón, que es 'acciones-asignacion'
    var accionesContenedor = boton.parentElement;
    
    // Desde el div padre, encuentra el siguiente 'hermano' que es el contenedor de detalles
    var detalles = accionesContenedor.nextElementSibling;

    // Alterna la visibilidad del contenedor de detalles
    if (detalles.style.display === "none" || detalles.style.display === "") {
        detalles.style.display = "flex"; // Muestra el contenido
    } else {
        detalles.style.display = "none"; // Oculta el contenido
    }
}


