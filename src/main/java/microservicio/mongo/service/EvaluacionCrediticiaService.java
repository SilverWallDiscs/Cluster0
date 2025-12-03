package microservicio.mongo.service;

import microservicio.mongo.model.EvaluacionCrediticia;
import microservicio.mongo.repository.EvaluacionCrediticiaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EvaluacionCrediticiaService {
    
    @Autowired
    private EvaluacionCrediticiaRepository repository;
    
    // 1. GET ALL
    public List<EvaluacionCrediticia> getAll() {
        return repository.findAll();
    }
    
    // 2. GET BY RUT
    public EvaluacionCrediticia getByRut(String rut) {
        return repository.findByRut(rut)
                .orElseThrow(() -> new RuntimeException("No se encontró evaluación para el RUT: " + rut));
    }
    
    // 3. DELETE BY usuarioId
    public String deleteByUsuarioId(String usuarioId) {
        repository.deleteByUsuarioId(usuarioId);
        return "Evaluaciones eliminadas para usuarioId: " + usuarioId;
    }
    
    // Método adicional para verificar existencia
    public boolean existsByRut(String rut) {
        return repository.findByRut(rut).isPresent();
    }
    
    // Método adicional para obtener por usuarioId
    public List<EvaluacionCrediticia> getByUsuarioId(String usuarioId) {
        return repository.findByUsuarioId(usuarioId);
    }
}