package com.tecnoplanta.dueloendpoints.controller;

import com.tecnoplanta.dueloendpoints.dto.PaginaDispositivoResponse;
import com.tecnoplanta.dueloendpoints.entity.Dispositivo;
import com.tecnoplanta.dueloendpoints.repository.DispositivoRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@Tag(name = "Dispositivos", description = "Endpoints para dispositivos con y sin paginación")
public class DispositivoController {

    private final DispositivoRepository repo;

    public DispositivoController(DispositivoRepository repo) {
        this.repo = repo;
    }

    // Endpoint A: sin paginación
    @GetMapping("/dispositivos")
    @Operation(summary = "Listar todos los dispositivos sin paginación")
    public ResponseEntity<?> listarTodos() {
        var lista = repo.findAll(); // devuelve los 80 000 registros
        return ResponseEntity.ok(lista);
    }

    // Endpoint B: con paginación
    @GetMapping("/dispositivos/paginado")
    @Operation(summary = "Listar dispositivos con paginación")
    public ResponseEntity<?> listarPaginado(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id,asc") String sort
    ) {
        // Regla de negocio: size > 50 -> 400
        if (size > 50) {
            return ResponseEntity.badRequest()
                    .body("El tamaño máximo permitido es 50");
        }

        // sort = "campo,direccion" (ejemplo: nombre,asc)
        String[] sortParams = sort.split(",");
        String sortField = sortParams[0];
        Sort.Direction direction = Sort.Direction.ASC;

        if (sortParams.length > 1 && "desc".equalsIgnoreCase(sortParams[1])) {
            direction = Sort.Direction.DESC;
        }

        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortField));
        Page<Dispositivo> pageResult = repo.findAll(pageable);

        PaginaDispositivoResponse respuesta = new PaginaDispositivoResponse(
                pageResult.getNumber(),
                pageResult.getSize(),
                pageResult.getTotalElements(),
                pageResult.getTotalPages(),
                pageResult.getContent()
        );

        return ResponseEntity.ok(respuesta);
    }
}