package com.transformation.numerique.service;

import com.transformation.numerique.entity.*;
import com.transformation.numerique.repository.*;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;

@Service
public class FacturationService {

    private final TimesheetRepository timesheetRepository;
    private final AffectationRepository affectationRepository;
    private final MissionRepository missionRepository;
    private final FactureRepository factureRepository;
    private static int compteurFacture = 1;

    public FacturationService(TimesheetRepository timesheetRepository, AffectationRepository affectationRepository,
                              MissionRepository missionRepository, FactureRepository factureRepository) {
        this.timesheetRepository = timesheetRepository;
        this.affectationRepository = affectationRepository;
        this.missionRepository = missionRepository;
        this.factureRepository = factureRepository;
    }

    public Facture genererFactureMission(String missionCode) {
        Mission mission = missionRepository.findByCode(missionCode)
                .orElseThrow(() -> new IllegalArgumentException("Mission introuvable."));

        List<Timesheet> timesheetsValides = timesheetRepository.findAll().stream()
                .filter(t -> t.getStatut() == StatutTimesheet.VALIDATED)
                .toList();

        Map<String, Double> tableJoursParConsultant = new HashMap<>();

        for (Timesheet ts : timesheetsValides) {
            double joursSurMission = ts.getLignes().stream()
                    .filter(ligne -> ligne.getMissionId().equals(missionCode))
                    .mapToDouble(LigneTimesheet::getFractionJour)
                    .sum();

            if (joursSurMission > 0) {
                tableJoursParConsultant.put(
                        ts.getConsultantId(),
                        tableJoursParConsultant.getOrDefault(ts.getConsultantId(), 0.0) + joursSurMission
                );
            }
        }

        List<DetailFactureConsultant> details = new ArrayList<>();
        BigDecimal montantTotalHT = BigDecimal.ZERO;

        for (Map.Entry<String, Double> entry : tableJoursParConsultant.entrySet()) {
            String consultantId = entry.getKey();
            Double totalJours = entry.getValue();

            List<Affectation> affectations = affectationRepository.findByConsultantId(Long.valueOf(consultantId));
            BigDecimal tjmNegocie = affectations.stream()
                    .filter(a -> a.getMission().getCode().equals(missionCode))
                    .map(Affectation::getTjmNegocie)
                    .findFirst()
                    .orElse(BigDecimal.ZERO);

            DetailFactureConsultant detail = new DetailFactureConsultant(consultantId, totalJours, tjmNegocie);
            details.add(detail);
            montantTotalHT = montantTotalHT.add(detail.getSousTotalHT());
        }

        String numFacture = "FACT-" + LocalDate.now().getYear() + "-" + String.format("%04d", compteurFacture++);

        Facture facture = new Facture(
                numFacture,
                LocalDate.now(),
                "Client Prédéfini",
                missionCode,
                details,
                montantTotalHT,
                StatutFacture.EMISE
        );

        return factureRepository.save(facture);
    }

    public Facture enregistrerPaiement(String numeroFacture, ModePaiement mode) {
        Facture facture = factureRepository.findByNumero(numeroFacture)
                .orElseThrow(() -> new IllegalArgumentException("Facture introuvable."));

        facture.setStatut(StatutFacture.PAYEE);
        return factureRepository.save(facture);
    }
}