package com.jorge.stockflow.mapper;

import com.jorge.stockflow.dto.CategoriaRequestDto;
import com.jorge.stockflow.dto.CategoriaResponseDto;
import com.jorge.stockflow.model.Categoria;
import org.springframework.stereotype.Component;
//le dice a spring que cree una instancia unica de esta clase
@Component
public class CategoriaMapper {
    //agarrra el formulario de entrada que mando el cliente y lo tranforma
    //en una ficha limpia de base de datos
    //osea recube los datos crudos del cliente y los tranforma pero sin id ni fecha
    //lo deja listo para que el repository los guarde en la bd
    public Categoria toEntity(CategoriaRequestDto dto) {
        if (dto == null) {
            return null;
        }
        return Categoria.builder()
                .nombre(dto.nombre().trim())
                .descripcion(dto.descripcion() != null ? dto.descripcion().trim() : null)
                .build();
    }
    //este es al revez, agarra la entidad ya formada ej categoria
    // crea un dto y se tranforma en un json para responderle al cliente
    public CategoriaResponseDto toResponseDto(Categoria entity) {
        if (entity == null) {
            return null;
        }
        return new CategoriaResponseDto(
                entity.getId(),
                entity.getNombre(),
                entity.getDescripcion(),
                entity.getEstado(),
                entity.getFechaCreacion(),
                entity.getFechaActualizacion()
        );
    }
}