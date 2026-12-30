package br.com.fredjoaquim.taskapi.dto;

import jakarta.validation.constraints.NotBlank;

public record TaskRequest(
        @NotBlank(message = "O título não pode ficar vazio") String titulo,
        String descricao,
        Boolean concluida,
        Long categoriaId
) {}