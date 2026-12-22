package org.example.service.transport;

import org.example.model.transport.Transport;
import org.example.repository.transport.TransportRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class TransportService {

    private final TransportRepository transportRepo;

    public TransportService(TransportRepository transportRepo) {
        this.transportRepo = transportRepo;
    }

    public List<Transport> getTransportList() {return transportRepo.findAll();}

    public Transport findById(UUID id) {
        return transportRepo.findById(id).orElseThrow(() -> new RuntimeException("There is no transport matching this uuid: "+id));
    }
}
