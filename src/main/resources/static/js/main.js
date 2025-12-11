document.addEventListener('DOMContentLoaded', function() {
    var modalEliminar = document.getElementById('modalEliminar');
    
    if (modalEliminar) {
        modalEliminar.addEventListener('show.bs.modal', function(event) {
            var button = event.relatedTarget;
            var trabajadorId = button.getAttribute('data-id');
            var trabajadorNombre = button.getAttribute('data-nombre');
            
            document.getElementById('nombreTrabajador').textContent = trabajadorNombre;
            document.getElementById('btnConfirmarEliminar').href = '/trabajadores/eliminar/' + trabajadorId;
        });
    }
});