package com.dr4.at.petfriends_transporte.transporte;

import lombok.Data;


@Data
public class PedidoEvento {
    private String tipoEvento;
    private Long idPedido;
    private Long idCliente;
    private Long frete;
    private StatusTransporte statusTransporte;
    private Endereco endereco;
    private Long idTransporte;
}
