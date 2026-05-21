package com.transformation.numerique.repository;

import com.transformation.numerique.entity.Consultant;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class ConsultantRepository {
    // Liste temporaire pour simuler la base de données
    private final List<Consultant> consultants = new ArrayList<>();

    public List<Consultant> findAll() {
        return consultants;
    }

    public Optional<Consultant> findById(Long id) {
        // Remplace par ton code JDBC ou garde la recherche en mémoire :
        return consultants.stream()
                .filter(c -> c.getId().equals(id)) // Ajuste selon le nom de ton getter d'ID
                .findFirst();
    }

    public Consultant save(Consultant consultant) {
        consultants.add(consultant);
        return consultant;
    }
}