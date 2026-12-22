package org.example.controller.transport;

import org.example.model.transport.Transport;
import org.example.service.transport.TransportService;
import org.example.service.transport.TransportItemService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
public class TransportController {
    private final TransportService service;
    private final TransportItemService transportItemService;

    public TransportController(TransportService service, TransportItemService transportItemService) {
        this.service = service;
        this.transportItemService = transportItemService;
    }

    @GetMapping("/transport")
    public List<Transport> findAllTransport() {return service.getTransportList();}
}
