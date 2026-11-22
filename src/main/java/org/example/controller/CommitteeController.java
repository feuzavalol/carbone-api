package org.example.controller;

import org.example.model.responses.CommitteeDTO;
import org.example.service.CommitteeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
public class CommitteeController {
    private final CommitteeService service;

    public CommitteeController(CommitteeService service) {

        this.service = service;
    }

    @GetMapping("/committee")
    public ResponseEntity<CommitteeDTO> findCommittee(
            @RequestParam UUID id
    ){
        CommitteeDTO response = service.getCommitteeDTO(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/committees")
    public ResponseEntity<Map<String,List<CommitteeDTO>>> findAllCommitteeByYear(
            @RequestParam int year
    ){
        List<CommitteeDTO> result = service.getAllCommitteeByYear(year);

        Map<String, List<CommitteeDTO>> success = Map.of("success",result);
        return ResponseEntity.ok(success);
    }

    @GetMapping("/years")
    public ResponseEntity<Map<String,List<Integer>>> findAllYear(){
        List<Integer> result = service.getYears();
        return  ResponseEntity.ok(Map.of("success",result));
    }

    @GetMapping("/categories")
    public ResponseEntity<Map<String,List<String>>> findAllRoles(
            @RequestParam int year
    ){
        List<String> result = service.getCategories(year);
        return  ResponseEntity.ok(Map.of("success",result));
    }

    @GetMapping("/isListe")
    public ResponseEntity<Boolean> isListe(
            @RequestParam UUID committeeId
    ){
        boolean result = service.isListe(committeeId);
        return ResponseEntity.ok(result);
    }
}
