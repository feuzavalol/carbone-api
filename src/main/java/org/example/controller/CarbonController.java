package org.example.controller;

import org.example.model.responses.CarbonResponse;
import org.example.service.CarbonService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
public class CarbonController {
    private final CarbonService service;

    public CarbonController(CarbonService service) {
        this.service = service;
    }

    @GetMapping("/foodCarbon")
    public ResponseEntity<CarbonResponse> findFoodCarbonValue(
            @RequestParam UUID objectId,
            @RequestParam double quantity
    ){
        CarbonResponse response = service.getFoodCarbonValue(objectId,quantity);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/goodCarbon")
    public ResponseEntity<CarbonResponse> findGoodCarbonValue(
            @RequestParam UUID objectId,
            @RequestParam double quantity
    ){
        CarbonResponse response = service.getGoodCarbonValue(objectId,quantity);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/transportCarbon")
    public ResponseEntity<CarbonResponse> findTransportCarbonValue(
            @RequestParam UUID objectId,
            @RequestParam double distance
    ){
        CarbonResponse response = service.getTransportCarbonValue(objectId,distance);
        return ResponseEntity.ok(response);
    }
}
