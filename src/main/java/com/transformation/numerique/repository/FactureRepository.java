package com.transformation.numerique.repository;

import com.transformation.numerique.entity.Facture;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class FactureRepository {
    private final List<Facture> factures = new ArrayList<>();

    public List<Facture> findAll() { return factures; }

    public Optional<Facture> findByNumero(String numero) {
        return factures.stream().filter(f -> f.getId().equals(numero)).findFirst();
    }

    public Facture save(Facture facture) {
        this.findByNumero(facture.getId()).ifPresent(factures::remove);
        factures.add(facture);
        return facture;
    }
}