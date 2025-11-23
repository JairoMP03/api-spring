package com.tecnoplanta.dueloendpoints.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc(addFilters = false) // 💥 Evita 403 por Spring Security
class DispositivoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void paginado_OK() throws Exception {
        mockMvc.perform(get("/api/dispositivos/paginado")
                .param("page", "0")
                .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.paginaActual").value(0))
                .andExpect(jsonPath("$.tamanioPagina").value(10))
                .andExpect(jsonPath("$.contenido").isArray());
    }

    @Test
    void paginado_SizeInvalido() throws Exception {
        mockMvc.perform(get("/api/dispositivos/paginado")
                .param("page", "0")
                .param("size", "100"))
                .andExpect(status().isBadRequest())
                .andExpect(content().string(
                        org.hamcrest.Matchers.containsString("tamaño máximo permitido")
                ));
    }
}