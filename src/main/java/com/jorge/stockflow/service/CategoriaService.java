package com.jorge.stockflow.service;

import com.jorge.stockflow.dto.CategoriaRequestDto;
import com.jorge.stockflow.dto.CategoriaResponseDto;

import java.util.List;
import java.util.UUID;

public interface CategoriaService {

    CategoriaResponseDto crear(CategoriaRequestDto requestDto);

    List<CategoriaResponseDto> listarActivas();

    CategoriaResponseDto obtenerPorId(UUID id);
}