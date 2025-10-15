document.addEventListener('DOMContentLoaded', function() {
    const botonesDesplegar = document.querySelectorAll('.btn-desplegar');

    botonesDesplegar.forEach(boton => {
        boton.addEventListener('click', function(event) {
            event.preventDefault(); // Previene el comportamiento predeterminado del enlace
            const tarjetaCliente = boton.closest('.tarjeta-cliente');
            // Si la tarjeta ya está expandida, la contrae. Si no, la expande.
            tarjetaCliente.classList.toggle('expandida');
        });
    });
});




document.addEventListener('DOMContentLoaded', () => {

    const filterRadios = document.querySelectorAll('input[name="estado-filtro"]');
    const searchInput = document.querySelector('.input-busqueda');
    const clientCards = document.querySelectorAll('.tarjeta-cliente');

    // Función para aplicar los filtros y la búsqueda
    const applyFilters = () => {
        const selectedFilter = document.querySelector('input[name="estado-filtro"]:checked').id.replace('filtro-', '');
        const searchTerm = searchInput.value.toLowerCase();

        clientCards.forEach(card => {
            const cardState = card.classList.contains('activo') ? 'activos' :
                              card.classList.contains('inactivo') ? 'inactivos' :
                              card.classList.contains('pendiente') ? 'pendientes' : 'todos';
            
            const cardText = card.textContent.toLowerCase();
            const matchesFilter = (selectedFilter === 'todos' || selectedFilter === cardState);
            const matchesSearch = cardText.includes(searchTerm);

            if (matchesFilter && matchesSearch) {
                card.style.display = 'block'; // Mostrar la tarjeta
            } else {
                card.style.display = 'none'; // Ocultar la tarjeta
            }
        });
    };

    // Event listeners para los filtros
    filterRadios.forEach(radio => {
        radio.addEventListener('change', applyFilters);
    });

    // Event listener para la barra de búsqueda
    searchInput.addEventListener('input', applyFilters);

    // Lógica para expandir/colapsar tarjetas
    clientCards.forEach(card => {
        const expandButton = card.querySelector('.btn-desplegar');
        const hiddenDetails = card.querySelector('.detalles-ocultos');

        if (expandButton && hiddenDetails) {
            expandButton.addEventListener('click', (e) => {
                e.preventDefault(); // Evita que la página se recargue
                card.classList.toggle('expanded');
            });
        }
    });

});