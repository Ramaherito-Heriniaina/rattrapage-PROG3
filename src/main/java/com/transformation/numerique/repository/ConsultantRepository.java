package com.transformation.numerique.repository;

import com.transformation.numerique.entity.Consultant;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class ConsultantRepository {

    private final List<Consultant> consultants = new ArrayList<>();

    public List<Consultant> findAll() {
        return consultants;
    }


    public Optional<Consultant> findByMatricule(String matricule) {
        return consultants.stream()
                .filter(c -> c.getMatricule() != null && c.getMatricule().equals(matricule))
                .findFirst();
    }

    public Consultant save(Consultant consultant) {
        this.findByMatricule(consultant.getId()).ifPresent(consultants::remove);
        consultants.add(consultant);
        return consultant;
    }
}