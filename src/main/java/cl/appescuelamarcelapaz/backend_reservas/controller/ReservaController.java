package cl.appescuelamarcelapaz.backend_reservas.controller;

import cl.appescuelamarcelapaz.backend_reservas.model.EstadoReserva;
import cl.appescuelamarcelapaz.backend_reservas.model.Reserva;
import cl.appescuelamarcelapaz.backend_reservas.repository.ReservaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reservas")
@CrossOrigin(origins = "*") // Para permitir peticiones desde la app
public class ReservaController {

    @Autowired
    private ReservaRepository reservaRepository;

    // 1. Listar todas las reservas
    @GetMapping
    public List<Reserva> listarReservas() {
        return reservaRepository.findAll();
    }

    // 2. Crear una reserva
    @PostMapping
    public Reserva crearReserva(@RequestBody Reserva reserva) {
        reserva.setFechaCreacion(LocalDateTime.now());
        reserva.setEstado(EstadoReserva.PENDIENTE);
        return reservaRepository.save(reserva);
    }

    // 3. Aprobar o Rechazar una reserva (Inspectoría)
    @PutMapping("/{id}/estado")
    public ResponseEntity<Reserva> actualizarEstado(
            @PathVariable Long id,
            @RequestBody Map<String, String> body) {

        return reservaRepository.findById(id).map(reserva -> {
            String nuevoEstado = body.get("estado");
            reserva.setEstado(EstadoReserva.valueOf(nuevoEstado));

            if (body.containsKey("justificacionRechazo")) {
                reserva.setJustificacionRechazo(body.get("justificacionRechazo"));
            }
            if (body.containsKey("archivoUri")) {
                reserva.setArchivoUri(body.get("archivoUri"));
            }
            if (body.containsKey("archivoNombre")) {
                reserva.setArchivoNombre(body.get("archivoNombre"));
            }

            return ResponseEntity.ok(reservaRepository.save(reserva));
        }).orElse(ResponseEntity.notFound().build());
    }
}