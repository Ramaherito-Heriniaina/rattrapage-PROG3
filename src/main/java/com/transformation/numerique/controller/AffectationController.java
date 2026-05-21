package com.transformation.numerique.controller;

import com.transformation.numerique.entity.Affectation;
import com.transformation.numerique.service.AffectationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/affectations")
public class AffectationController {

    private final AffectationService affectationService;

    public AffectationController(AffectationService affectationService) {
        this.affectationService = affectationService;
    }


    @PostMapping
    public ResponseEntity<?> affecterConsultant(@RequestBody Affectation affectation) {
        try {
            Affectation nouvelleAffectation = affectationService.affecterConsultant(affectation);
            return ResponseEntity.ok(nouvelleAffectation);
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}