package com.ejemplo.buscadortecnologias.repository;
import com.ejemplo.buscadortecnologias.model.Tecnologia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TecnologiaRepository extends JpaRepository<Tecnologia,Long> {

        @Query("""
    
    SELECT t FROM Tecnologia t
    
    WHERE LOWER(t.nombre) LIKE LOWER(CONCAT('%', :buscar, '%'))
    
    OR LOWER(t.categoria) LIKE LOWER(CONCAT('%', :buscar, '%'))
    
    OR LOWER(t.descripcion) LIKE LOWER(CONCAT('%', :buscar, '%'))
    
    """)
        List<Tecnologia> buscarTecnologias(@Param("buscar") String buscar);
        
}
