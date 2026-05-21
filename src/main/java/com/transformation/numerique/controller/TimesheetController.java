package com.transformation.numerique.controller;

import com.transformation.numerique.entity.Consultant;
import com.transformation.numerique.entity.Timesheet;
import com.transformation.numerique.service.TimesheetService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/timesheets")
public class TimesheetController {

    private final TimesheetService timesheetService;

    public TimesheetController(TimesheetService timesheetService) {
        this.timesheetService = timesheetService;
    }


    @PostMapping
    public ResponseEntity<?> soumettreTimesheet(@RequestBody Timesheet timesheet) {
        try {
            Consultant auteur = new Consultant();
            auteur.setId(timesheet.getConsultantId());

            Timesheet resultat = timesheetService.soumettreTimesheet(timesheet, auteur);
            return ResponseEntity.ok(resultat);
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }


    @PutMapping("/{id}/valider")
    public ResponseEntity<?> validerTimesheet(@PathVariable String id, @RequestBody Consultant validateur) {
        try {
            Timesheet resultat = timesheetService.validerTimesheet(id, validateur);
            return ResponseEntity.ok(resultat);
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}