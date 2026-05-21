package com.transformation.numerique.service;

import com.transformation.numerique.entity.*;
import com.transformation.numerique.repository.TimesheetRepository;
import org.springframework.stereotype.Service;


import java.util.Map;
import java.util.stream.Collectors;

@Service
public class TimesheetService {

    private final TimesheetRepository timesheetRepository;

    public TimesheetService(TimesheetRepository timesheetRepository) {
        this.timesheetRepository = timesheetRepository;
    }


    public Timesheet soumettreTimesheet(Timesheet timesheet, Consultant quiModifie) {

        Timesheet existant = timesheetRepository.findById(timesheet.getId()).orElse(null);
        if (existant != null && existant.getStatut() == StatutTimesheet.VALIDATED) {
            if (quiModifie.getGrade() != Grade.ASSOCIE) {
                throw new IllegalStateException("Un timesheet validé ne peut plus être modifié, sauf par un associé.");
            }
        }


        Map<Object, Double> totalParJour = timesheet.getLignes().stream()
                .collect(Collectors.groupingBy(
                        LigneTimesheet::getDate,
                        Collectors.summingDouble(LigneTimesheet::getFractionJour)
                ));

        for (Map.Entry<Object, Double> entry : totalParJour.entrySet()) {
            if (entry.getValue() > 1.0) {
                throw new IllegalArgumentException("Le total déclaré pour le " + entry.getKey() + " dépasse la limite de 1.0 jour (Saisie: " + entry.getValue() + ").");
            }
        }

        timesheet.setStatut(StatutTimesheet.SUBMITTED);
        return timesheetRepository.save(timesheet);
    }


    public Timesheet validerTimesheet(String timesheetId, Consultant validateur) {
        Timesheet timesheet = timesheetRepository.findById(timesheetId)
                .orElseThrow(() -> new IllegalArgumentException("Timesheet introuvable."));

        if (validateur.getGrade() != Grade.MANAGER && validateur.getGrade() != Grade.ASSOCIE) {
            throw new IllegalStateException("Seul un manager référent ou un associé peut valider un timesheet.");
        }

        timesheet.setStatut(StatutTimesheet.VALIDATED);
        return timesheetRepository.save(timesheet);
    }
}