// ===============================
// Obtener posición del navegador
// ===============================

function obtenerUbicacion(callback) {
    if (!navigator.geolocation) {
        alert("Tu navegador no soporta Geolocalización");
        return;
    }

    navigator.geolocation.getCurrentPosition(
        function (pos) {
            callback(pos.coords.latitude, pos.coords.longitude);
        },
        function (err) {
            alert("Error obteniendo ubicación: " + err.message);
        },
        { enableHighAccuracy: true }
    );
}

// ===============================
// Check-in
// ===============================

function registrarCheckIn(visitaId) {
    obtenerUbicacion(function (lat, lng) {

        fetch(`/visitas-tecnicos/checkin/${visitaId}`, {
            method: "POST",
            headers: { "Content-Type": "application/x-www-form-urlencoded" },
            body: `lat=${lat}&lng=${lng}`
        })
            .then(r => r.text())
            .then(txt => {
                alert("Check-in registrado correctamente.");
                location.reload();
            })
            .catch(err => alert("Error al registrar check-in: " + err));
    });
}

// ===============================
// Check-out
// ===============================

function registrarCheckOut(visitaId) {
    obtenerUbicacion(function (lat, lng) {

        fetch(`/visitas-tecnicos/checkout/${visitaId}`, {
            method: "POST",
            headers: { "Content-Type": "application/x-www-form-urlencoded" },
            body: `lat=${lat}&lng=${lng}`
        })
            .then(r => r.text())
            .then(txt => {
                alert("Check-out registrado correctamente.");
                location.reload();
            })
            .catch(err => alert("Error al registrar check-out: " + err));
    });
}
