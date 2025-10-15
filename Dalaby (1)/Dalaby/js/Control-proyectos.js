document.addEventListener('DOMContentLoaded', function() {
    const tarjetas = document.querySelectorAll('.tarjeta-proyecto-wrapper');

    tarjetas.forEach(tarjeta => {
        const areaClic = tarjeta.querySelector('.tarjeta-proyecto');
        const panelDesplegable = tarjeta.querySelector('.panel-detalle-proyecto');
        const icono = tarjeta.querySelector('.icono-desplegable');

        areaClic.addEventListener('click', () => {
            panelDesplegable.classList.toggle('visible');
            icono.classList.toggle('girado');
        });
    });
});





