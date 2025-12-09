package com.dr4.at.petfriends_transporte.listeners;

import com.dr4.at.petfriends_transporte.transporte.PedidoEvento;
import com.dr4.at.petfriends_transporte.transporte.TransporteService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class PedidoListener {
    private TransporteService transporteService;

    public PedidoListener(TransporteService transporteService) {
        this.transporteService = transporteService;
    }

    @KafkaListener(topics = "petfriendsPedidos", groupId = "transporte")
    void listener(PedidoEvento evento){
        switch (evento.getTipoEvento()) {
            case "CRIADO":
                transporteService.createTransporte(evento);
            break;
            case "CANCELADO":
                transporteService.deleteTransporte(evento.getIdTransporte());
            break;
            case "UPDATE":
                transporteService.updateTransporte(evento);
            break;
            default:
            break;
        }
    }
}
