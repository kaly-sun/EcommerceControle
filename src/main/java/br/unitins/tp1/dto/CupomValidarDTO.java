package br.unitins.tp1.dto;

import jakarta.validation.constraints.NotBlank;

public record CupomValidarDTO(
    @NotBlank(message = "O código do cupom é obrigatório.")
    String codigo
) {}
