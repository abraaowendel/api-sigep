package com.api.sigep.model.entities;

import com.api.sigep.model.enums.TipoVinculo;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "TB_VINCULOS")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Vinculo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private TipoVinculo tipoVinculo;
    private Long numeroContrato;
    private LocalDate dataAdmissao;
    private LocalDate dataDesligamento;
    private Integer cargaHoraria;

}
