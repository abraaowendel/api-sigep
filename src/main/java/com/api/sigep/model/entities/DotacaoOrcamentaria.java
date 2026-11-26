package com.api.sigep.model.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "TB_DOTACOES_ORCAMENTARIAS")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DotacaoOrcamentaria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Integer exercicio;
    private final String codigoOrgao = "";
    private final String descricaoOrgao = "";
    private final String codigoUnidade = "";
    private final String descricaoUniodade = "";
    private final String programaTrabalho = "";
    private final String descricaoPrograma = "";
    private final String elementoDespesa = "";
    private final String descricaoElemento = "";
    private final String fonteRecurso = "";
    private boolean ativo;


}
