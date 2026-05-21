package com.transformation.numerique.repository;

import com.transformation.numerique.entity.Affectation;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Repository
public class AffectationRepository {
    private final List<Affectation> affectations = new ArrayList<>();

    public List<Affectation> findAll() {
        return affectations;
    }

    public Affectation save(Affectation affectation) {
        affectations.add(affectation);
        return affectation;
    }


    public List<Affectation> findByCodeMission(String codeMission) {
        return affectations.stream()
                .filter(a -> a.getMission().getCode().equals(codeMission))
                .collect(Collectors.toList());
    }

    public List<Affectation> findByConsultantId(Long consultantId) {
        return affectations.stream()
                .filter(a -> a.getConsultant() != null && a.getConsultant().getId().equals(consultantId))
                .collect(Collectors.toList());
    }
}