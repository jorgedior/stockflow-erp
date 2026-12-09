package com.jorge.stockflow.service.impl;

import com.jorge.stockflow.dto.CategoriaRequestDto;
import com.jorge.stockflow.dto.CategoriaResponseDto;
import com.jorge.stockflow.exception.BusinessException;
import com.jorge.stockflow.exception.ResourceNotFoundException;
import com.jorge.stockflow.mapper.CategoriaMapper;
import com.jorge.stockflow.model.Categoria;
import com.jorge.stockflow.model.enums.EstadoEntidad;
import com.jorge.stockflow.repository.CategoriaRepository;
import com.jorge.stockflow.service.CategoriaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CategoriaServiceImpl implements CategoriaService {

    private final CategoriaRepository categoriaRepository;
    private final CategoriaMapper categoriaMapper;

    @Override
    @Transactional
    public CategoriaResponseDto crear(CategoriaRequestDto requestDto) {
        String nombreLimpio = requestDto.nombre().trim();

        if (categoriaRepository.existsByNombreIgnoreCase(nombreLimpio)) {
            throw new BusinessException("Ya existe una categoría con el nombre: " + nombreLimpio);
        }

        Categoria categoria = categoriaMapper.toEntity(requestDto);
        Categoria guardada = categoriaRepository.save(categoria);

        return categoriaMapper.toResponseDto(guardada);
    }

    @Override
    @Transactional(readOnly = true)
    //con todos esos "." agarra una lista de entidades crudas y las pasa por el mapper
    // y arma una lista limpia de dto para pasarlas a json
    public List<CategoriaResponseDto> listarActivas() {
        return categoriaRepository.findByEstado(EstadoEntidad.ACTIVO)
                .stream()
                .map(categoriaMapper::toResponseDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public CategoriaResponseDto obtenerPorId(UUID id) {
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoría no encontrada con ID: " + id));

        return categoriaMapper.toResponseDto(categoria);
    }
}