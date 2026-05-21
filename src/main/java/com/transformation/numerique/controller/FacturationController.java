package com.transformation.numerique.controller;

import com.transformation.numerique.entity.Facture;
import com.transformation.numerique.service.FacturationService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/invoices")
public class FacturationController {

    private final FacturationService facturationService;

    public FacturationController(FacturationService facturationService) {
        this.facturationService = facturationService;
    }


    @PostMapping
    public Facture generateInvoice(@RequestBody Map<String, String> request) {
        String missionId = request.get("missionId");
        return facturationService.genererFactureMission(missionId);
    }
}