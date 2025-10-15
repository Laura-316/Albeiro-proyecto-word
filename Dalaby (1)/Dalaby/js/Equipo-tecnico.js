document.addEventListener('DOMContentLoaded', function() {
    // Selecciona todas las tarjetas principales de los técnicos
    const tarjetasPrincipales = document.querySelectorAll('.tarjeta-tecnico');

    tarjetasPrincipales.forEach(tarjeta => {
        // Agrega un "escuchador de eventos" de clic a cada tarjeta
        tarjeta.addEventListener('click', function(event) {
            // Evita que el clic en el ícono de opciones dispare el evento del panel
            if (event.target.closest('.tecnico-opciones')) {
                return; 
            }
            
            // Encuentra el contenedor padre que agrupa la tarjeta y el panel de detalles
            const contenedorPadre = this.closest('.tecnico-card-wrapper');
            
            // Encuentra el panel de detalles dentro de ese contenedor
            const panelDetalle = contenedorPadre.querySelector('.tecnico-detalle-panel');
            
            // Alterna la clase 'oculto' para mostrar u ocultar el panel
            panelDetalle.classList.toggle('oculto');
        });
    });
});