package com.transformation.numerique.controller;

import com.transformation.numerique.entity.Consultant;
import com.transformation.numerique.repository.ConsultantRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/consultants")
public class ConsultantController {

    private final ConsultantRepository consultantRepository;

    public ConsultantController(ConsultantRepository consultantRepository) {
        this.consultantRepository = consultantRepository;
    }

    @PostMapping
    public Consultant createConsultant(@RequestBody Consultant consultant) {
        return consultantRepository.save(consultant);
    }
}