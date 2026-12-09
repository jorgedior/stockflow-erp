package com.jorge.stockflow.controller;

import com.jorge.stockflow.dto.CategoriaRequestDto;
import com.jorge.stockflow.dto.CategoriaResponseDto;
import com.jorge.stockflow.service.CategoriaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;
//marca como se recepciona como vimos en la teoria
@RestController
@RequestMapping("/api/v1/categorias")
@RequiredArgsConstructor
public class CategoriaController {

    private final CategoriaService categoriaService;

    //post es como crear
    @PostMapping
    //recibe el json y los tranforma en un resquestdto y se fiaj uqe cumplas las reglas
    //como el tamaño y esom si algo esta mal manda su respectivo codigo de error 400
    public ResponseEntity<CategoriaResponseDto> crear(@Valid @RequestBody CategoriaRequestDto requestDto) {
        CategoriaResponseDto creada = categoriaService.crear(requestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    @GetMapping
    //le pide al service que todas las categorias que esten en activo y las devuelve
    //en lista json con su codigo 200 que es ok
    public ResponseEntity<List<CategoriaResponseDto>> listarActivas() {
        return ResponseEntity.ok(categoriaService.listarActivas());
    }

    @GetMapping("/{id}")
    //recibe el uuid y devuelve el json con esa categoria
    public ResponseEntity<CategoriaResponseDto> obtenerPorId(@PathVariable UUID id) {
        return ResponseEntity.ok(categoriaService.obtenerPorId(id));
    }
}