package com.jorge.stockflow.repository;

import com.jorge.stockflow.model.Categoria;
import com.jorge.stockflow.model.enums.EstadoEntidad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, UUID> {

    boolean existsByNombreIgnoreCase(String nombre);

    List<Categoria> findByEstado(EstadoEntidad estado);
}