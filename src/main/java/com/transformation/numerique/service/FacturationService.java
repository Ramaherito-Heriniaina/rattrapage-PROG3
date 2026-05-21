package com.transformation.numerique.service;

import com.transformation.numerique.entity.*;
import com.transformation.numerique.repository.*;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
public class FacturationService {
    private final FactureRepository factureRepo;
    private final LigneTimesheetRepository timesheetRepo;
    private final MissionRepository missionRepo;
    private final AffectationRepository affectationRepo;

    public FacturationService(FactureRepository fr, LigneTimesheetRepository tr, MissionRepository mr, AffectationRepository ar) {
        this.factureRepo = fr;
        this.timesheetRepo = tr;
        this.missionRepo = mr;
        this.affectationRepo = ar;
    }

    public void genererFacture(String missionId) {
        Mission mission = missionRepo.findById(missionId)
                .orElseThrow(() -> new IllegalArgumentException("Mission introuvable"));

        // 1. Récupérer tous les timesheets VALIDÉS pour cette mission
        List<LigneTimesheet> lignes = timesheetRepo.findValideesByMission(missionId);
        BigDecimal montantTotal = BigDecimal.ZERO;

        for (LigneTimesheet l : lignes) {
            // 2. Récupérer le TJM négocié de l'affectation du consultant
            BigDecimal tjm = affectationRepo.findTjmByMissionAndConsultant(missionId, l.getConsultantId());
            montantTotal = montantTotal.add(tjm.multiply(l.getFractionJour()));
        }


        Facture f = new Facture();
        f.setId(UUID.randomUUID().toString());
        f.setMissionId(missionId);
        f.setMontantTotal(montantTotal);
        f.setStatut(String.valueOf(StatutFacture.EMISE));
        factureRepo.save(f);
    }

    public Facture genererFactureMission(String missionId) {
        return null;
    }
}