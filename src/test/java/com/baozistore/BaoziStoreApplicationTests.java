package com.baozistore;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.hamcrest.Matchers.greaterThanOrEqualTo;
import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class BaoziStoreApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void fluxoCompletoCrudBaoziStore() throws Exception {
        MvcResult clienteRes = mockMvc.perform(post("/clientes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "nome": "Marcelo5215612",
                                  "clienteDesde": "2026-11-26"
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.nome").value("Marcelo5215612"))
                .andExpect(jsonPath("$.clienteDesde").value("2026-11-26"))
                .andReturn();

        JsonNode clienteJson = objectMapper.readTree(clienteRes.getResponse().getContentAsString());
        long clienteId = clienteJson.get("id").asLong();

        MvcResult produtoRes = mockMvc.perform(post("/produtos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "nome": "Baozi Tradicional de Carne",
                                  "preco": 12.50,
                                  "estoque": true
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.nome").value("Baozi Tradicional de Carne"))
                .andExpect(jsonPath("$.preco").value(12.50))
                .andExpect(jsonPath("$.estoque").value(true))
                .andReturn();

        JsonNode produtoJson = objectMapper.readTree(produtoRes.getResponse().getContentAsString());
        long produtoId = produtoJson.get("id").asLong();

        String pedidoBody = String.format("""
                {
                  "clienteId": %d,
                  "produtoId": %d,
                  "quantidade": 4
                }
                """, clienteId, produtoId);

        MvcResult pedidoRes = mockMvc.perform(post("/pedidos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(pedidoBody))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.clienteId").value(clienteId))
                .andExpect(jsonPath("$.produtoId").value(produtoId))
                .andExpect(jsonPath("$.quantidade").value(4))
                .andReturn();

        JsonNode pedidoJson = objectMapper.readTree(pedidoRes.getResponse().getContentAsString());
        long pedidoId = pedidoJson.get("id").asLong();

        mockMvc.perform(post("/pedidos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(String.format("""
                                {
                                  "clienteId": 99999,
                                  "produtoId": %d,
                                  "quantidade": 1
                                }
                                """, produtoId)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.erro").exists());

        mockMvc.perform(get("/clientes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(1))));

        mockMvc.perform(get("/produtos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(1))));

        mockMvc.perform(get("/pedidos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(1))));

        mockMvc.perform(get("/clientes/" + clienteId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("Marcelo5215612"));

        mockMvc.perform(get("/produtos/" + produtoId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("Baozi Tradicional de Carne"));

        mockMvc.perform(get("/pedidos/" + pedidoId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.quantidade").value(4));

        mockMvc.perform(put("/pedidos/" + pedidoId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(String.format("""
                                {
                                  "clienteId": %d,
                                  "produtoId": %d,
                                  "quantidade": 6
                                }
                                """, clienteId, produtoId)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.quantidade").value(6));

        mockMvc.perform(delete("/pedidos/" + pedidoId))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/pedidos/" + pedidoId))
                .andExpect(status().isNotFound());
    }
}
