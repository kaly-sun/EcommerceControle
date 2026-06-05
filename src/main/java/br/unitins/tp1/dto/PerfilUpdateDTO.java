package br.unitins.tp1.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * DTO para atualização dos dados pessoais do usuário logado.
 * A senha atual é exigida como confirmação antes de salvar as alterações.
 */
public record PerfilUpdateDTO(

    @NotBlank(message = "O nome é obrigatório.")
    String nome,

    @NotBlank(message = "O telefone é obrigatório.")
    String telefone,

    @NotBlank(message = "A senha atual é obrigatória para confirmar as alterações.")
    String senhaAtual

) {}
