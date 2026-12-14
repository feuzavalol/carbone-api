package org.example.controller;

import org.example.model.Committee;
import org.example.model.requests.CreateCommitteeRequest;
import org.example.model.responses.CommitteeDTO;
import org.example.security.AuthenticatedUser;
import org.example.security.SecurityUtil;
import org.example.service.CommitteeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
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

    @PostMapping("/committee")
    public ResponseEntity<Map<String,CommitteeDTO>> createCommittee(
            @RequestBody CreateCommitteeRequest request,
            @AuthenticationPrincipal AuthenticatedUser currentUser
    ){
        if (SecurityUtil.isUserAdmin(currentUser)){
            Committee result = service.createCommittee(request.getCommittee());
            Map<String,CommitteeDTO> map = Map.of("success",new CommitteeDTO(result.getId(),result.getCategory(),result.getNumber(),result.getYear()));
            return  ResponseEntity.ok(map);
        }
        return  ResponseEntity.status(HttpStatus.FORBIDDEN).build();
    }

    @GetMapping("/committees")
    public ResponseEntity<Map<String,List<CommitteeDTO>>> findAllCommitteeByYear(
            @RequestParam int year
    ){
        List<CommitteeDTO> result = service.getAllCommitteeByYear(year);

        Map<String, List<CommitteeDTO>> success = Map.of("success",result);
        return ResponseEntity.ok(success);
    }

    @GetMapping("/allCommittees")
    public ResponseEntity<Map<String,List<CommitteeDTO>>> findAllCommittee(){
        List<CommitteeDTO> result = service.getAllCommittee();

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

    @GetMapping("/committeeCategories")
    public ResponseEntity<Map<String,List<String>>> findAllCategories(
    ){
        List<String> result = service.getAllCategories();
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
