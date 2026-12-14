package org.example.service;

import org.example.model.*;
import org.example.model.responses.CommitteeDTO;
import org.example.repository.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class CommitteeService {

    private final CommitteeRepo repo;
    private final CarbonService carbonService;

    public CommitteeService(CommitteeRepo repo, CarbonService carbonService) {

        this.repo = repo;
        this.carbonService = carbonService;
    }

    public CommitteeDTO getCommitteeDTO(UUID id) {
        Committee committee = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Committee not found for id:" + id));
        return new CommitteeDTO(committee.getId(),committee.getCategory(),committee.getNumber(),committee.getYear());
    }

    public Committee getCommittee(UUID id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Committee not found for id:" + id));
    }

    private List<CommitteeDTO> convertToDTO(List<Committee> committeeList){
        List<CommitteeDTO> result = new ArrayList<>();
        for (Committee committee : committeeList){
            result.add(new CommitteeDTO(committee.getId(),committee.getCategory(),committee.getNumber(),committee.getYear()));
        }
        return result;
    }

    public List<CommitteeDTO> getAllCommitteeByYear(int year){
        List<Committee> committeeList = repo.findByYear(year)
                .orElseThrow(() -> new RuntimeException("Committees not found for year:" + year));

        return convertToDTO(committeeList);
    }

    public List<Integer> getYears() {
        return repo.findAll().stream().map(Committee::getYear).distinct().toList();
    }

    public List<String> getCategories(int year) {
        List<Committee> committeeList = repo.findByYear(year)
                .orElse(new ArrayList<>());
        return committeeList.stream().map(committee -> committee.getCategory().toString()).distinct().toList();
    }

    public boolean isListe(UUID id) {
        Committee committee = repo.findById(id).orElse(null);
        if (committee == null) {throw new RuntimeException("Committee not found for id:" + id);}
        return committee.isListe();
    }

    public Committee findCommittee(CommitteeCategory category,int number, int year){
        Committee committee;
        if (number == 0){
            committee = repo.findByCategoryAndYear(
                    category,
                    year).orElseThrow(() -> new RuntimeException("No committee found with these informations: "+category+ " - "+year));
        }
        else {
            committee = repo.findByCategoryAndNumberAndYear(
                    category,
                    number,
                    year).orElseThrow(() -> new RuntimeException("No committee found with these informations: " + category + " - n°" + number + " - " + year));
        }
        return committee;
    }
}
