package microservicio.mongo.controller;

import microservicio.mongo.model.EvaluacionCrediticia;
import microservicio.mongo.service.EvaluacionCrediticiaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/evaluaciones")
@CrossOrigin(origins = "*")
public class EvaluacionCrediticiaController {
    
    @Autowired
    private EvaluacionCrediticiaService service;
    
    // 1. GET ALL
    @GetMapping
    public ResponseEntity<List<EvaluacionCrediticia>> getAll() {
        try {
            List<EvaluacionCrediticia> evaluaciones = service.getAll();
            return new ResponseEntity<>(evaluaciones, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    // 2. GET BY RUT
    @GetMapping("/rut/{rut}")
    public ResponseEntity<?> getByRut(@PathVariable String rut) {
        try {
            EvaluacionCrediticia evaluacion = service.getByRut(rut);
            return new ResponseEntity<>(evaluacion, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(
                Map.of("mensaje", e.getMessage()),
                HttpStatus.NOT_FOUND
            );
        }
    }
    
    // 3. DELETE BY usuarioId
    @DeleteMapping("/usuario/{usuarioId}")
    public ResponseEntity<?> deleteByUsuarioId(@PathVariable String usuarioId) {
        try {
            String mensaje = service.deleteByUsuarioId(usuarioId);
            return new ResponseEntity<>(
                Map.of("mensaje", mensaje),
                HttpStatus.OK
            );
        } catch (Exception e) {
            return new ResponseEntity<>(
                Map.of("error", "Error al eliminar: " + e.getMessage()),
                HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }
    
    // Endpoint adicional: GET BY usuarioId
    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<?> getByUsuarioId(@PathVariable String usuarioId) {
        try {
            List<EvaluacionCrediticia> evaluaciones = service.getByUsuarioId(usuarioId);
            if (evaluaciones.isEmpty()) {
                return new ResponseEntity<>(
                    Map.of("mensaje", "No se encontraron evaluaciones para el usuarioId: " + usuarioId),
                    HttpStatus.NOT_FOUND
                );
            }
            return new ResponseEntity<>(evaluaciones, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(
                Map.of("error", e.getMessage()),
                HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }
    
    // Endpoint adicional: Verificar si existe por RUT
    @GetMapping("/existe/{rut}")
    public ResponseEntity<?> existePorRut(@PathVariable String rut) {
        try {
            boolean existe = service.existsByRut(rut);
            return new ResponseEntity<>(
                Map.of("existe", existe),
                HttpStatus.OK
            );
        } catch (Exception e) {
            return new ResponseEntity<>(
                Map.of("error", e.getMessage()),
                HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }
}