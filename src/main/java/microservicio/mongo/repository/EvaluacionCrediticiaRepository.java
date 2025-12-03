package microservicio.mongo.repository;


import microservicio.mongo.model.EvaluacionCrediticia;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EvaluacionCrediticiaRepository extends MongoRepository<EvaluacionCrediticia, String> {
    
    // Buscar por RUT (exact match)
    Optional<EvaluacionCrediticia> findByRut(String rut);
    
    // Buscar todas las evaluaciones
    List<EvaluacionCrediticia> findAll();
    
    // Eliminar por usuarioId
    void deleteByUsuarioId(String usuarioId);
    
    // Buscar por usuarioId
    List<EvaluacionCrediticia> findByUsuarioId(String usuarioId);
}