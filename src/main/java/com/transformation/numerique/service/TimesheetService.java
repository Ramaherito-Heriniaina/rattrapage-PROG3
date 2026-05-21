package com.transformation.numerique.service;

import com.transformation.numerique.entity.*;
import com.transformation.numerique.repository.LigneTimesheetRepository;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;

@Service
public class TimesheetService {
    private final LigneTimesheetRepository repository;

    public TimesheetService(LigneTimesheetRepository repository) {
        this.repository = repository;
    }

    public void declarerTemps(LigneTimesheet ligne) throws Exception {
        BigDecimal totalJour = repository.getSommeFractionParJour(ligne.getConsultantId(), ligne.getDate());
        if (totalJour.add(ligne.getFractionJour()).compareTo(BigDecimal.ONE) > 0) {
            throw new Exception("Saisie invalide : total journée dépasse 1.");
        }
        repository.save(ligne);
    }

    // CORRECTION : Le paramètre doit être un Timesheet ts, pas un Consultant ts
    public void validerTimesheet(Timesheet ts, Consultant validateur) throws Exception {
        Grade gradeValidateur = Grade.valueOf(validateur.getGrade());
        if (gradeValidateur != Grade.MANAGER) {
            throw new Exception("Seul un MANAGER peut valider un timesheet.");
        }

        // Assurez-vous que votre entité Timesheet possède bien les méthodes setStatut et getStatut
        ts.setStatut(StatutTimesheet.VALIDATED.name());
        repository.updateStatut(ts);
    }

    public void modifierTimesheet(Timesheet ts, Consultant modificateur) throws Exception {
        Grade gradeModificateur = Grade.valueOf(modificateur.getGrade());

        // Assurez-vous que ts.getStatut() retourne bien un String pour valueOf()
        StatutTimesheet statutActuel = StatutTimesheet.valueOf(ts.getStatut());

        if (statutActuel == StatutTimesheet.VALIDATED && gradeModificateur != Grade.ASSOCIE) {
            throw new Exception("Modification interdite : seul un ASSOCIE peut modifier un timesheet déjà validé.");
        }
        repository.update(ts);
    }

    public boolean validerChargeSemaine(String consultantId, String semaine) {
        BigDecimal totalCharge = repository.getChargeConsultantSemaine(consultantId, semaine);
        return totalCharge.compareTo(new BigDecimal("5.0")) <= 0;
    }

    public Timesheet soumettreTimesheet(Timesheet timesheet, Consultant auteur) {
        return null;
    }
}