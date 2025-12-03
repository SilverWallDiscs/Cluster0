package microservicio.mongo.model;


import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.util.List;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "evaluaciones_crediticias")
public class EvaluacionCrediticia {
    
    @Id
    private String _id;
    
    @Field("usuarioId")
    private String usuarioId;
    
    @Field("fecha")
    private String fecha;
    
    @Field("condicion_laboral")
    private CondicionLaboral condicionLaboral;
    
    @Field("resultados")
    private Resultados resultados;
    
    @Field("rut")
    private String rut;
    
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CondicionLaboral {
        private String tipo;
        private String calculo;
        
        @Field("renta_declarada")
        private Integer renta_declarada;
    }
    
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Resultados {
        
        @Field("creditos_aprobados")
        private List<Map<String, Object>> creditos_aprobados;

        @Field("creditos_rechazados")
        private List<Map<String, Object>> creditos_rechazados;
    }
}