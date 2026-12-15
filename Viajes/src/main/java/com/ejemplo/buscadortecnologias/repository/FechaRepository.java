package com.ejemplo.buscadortecnologias.repository;
import com.ejemplo.buscadortecnologias.model.Fecha;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface FechaRepository extends JpaRepository<Fecha,Long> {

        @Query("SELECT f FROM Fecha f")
        List<Fecha> fechas();
        
}
