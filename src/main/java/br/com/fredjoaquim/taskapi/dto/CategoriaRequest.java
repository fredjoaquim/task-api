package br.com.fredjoaquim.taskapi.dto;

import jakarta.validation.constraints.NotBlank;

public record CategoriaRequest(
        @NotBlank(message = "O nome não pode ficar vazio") String nome
) {}
