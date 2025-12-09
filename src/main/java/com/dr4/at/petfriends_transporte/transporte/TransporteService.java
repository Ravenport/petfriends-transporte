package com.dr4.at.petfriends_transporte.transporte;

import org.springframework.stereotype.Service;

@Service
public class TransporteService {
    private TransporteRepository transporteRepository;

    public TransporteService(TransporteRepository transporteRepository) {
        this.transporteRepository = transporteRepository;
    }

    public void createTransporte(PedidoEvento pedidoEvento) {
        try {
            Transporte transporte = mountTransporte(pedidoEvento, StatusTransporte.EM_PROCESSAMENTO);
            transporteRepository.save(transporte);
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    public void deleteTransporte(Long pedidoId) {
        try {
            transporteRepository.deleteById(pedidoId);
        } catch (Exception e) {
            throw new IllegalArgumentException(e.getMessage());
        }
    }

    public void updateTransporte(PedidoEvento pedidoEvento) {
        try {
            Transporte transporte = transporteRepository.findById(pedidoEvento.getIdTransporte()).get();

            transporte.setEndereco(pedidoEvento.getEndereco());
            transporte.setFrete(pedidoEvento.getFrete());
            transporte.setStatus(pedidoEvento.getStatusTransporte());

            transporteRepository.save(transporte);
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    private Transporte mountTransporte(PedidoEvento pedidoEvento, StatusTransporte statusTransporte) {
        Transporte transporte = new Transporte();
        transporte.setIdCliente(pedidoEvento.getIdCliente());
        transporte.setIdPedido(pedidoEvento.getIdPedido());
        transporte.setFrete(pedidoEvento.getFrete());
        transporte.setStatus(statusTransporte);
        transporte.setEndereco(pedidoEvento.getEndereco());

        return transporte;
    }
}
