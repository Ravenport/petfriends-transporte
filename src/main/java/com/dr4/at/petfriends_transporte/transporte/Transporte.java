package com.dr4.at.petfriends_transporte.transporte;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Transporte {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private Long idCliente;

    @Column
    private Long idPedido;

    @Column
    private Long frete;

    @Column
    private StatusTransporte status;

    @Embedded
    private Endereco endereco;
}
