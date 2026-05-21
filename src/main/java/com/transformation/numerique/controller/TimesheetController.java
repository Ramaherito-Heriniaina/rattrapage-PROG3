package com.transformation.numerique.controller;

import com.transformation.numerique.entity.*;
import com.transformation.numerique.repository.TimesheetRepository;
import com.transformation.numerique.service.TimesheetService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/timesheets")
public class TimesheetController {
    private final TimesheetService timesheetService;
    private final TimesheetRepository timesheetRepository;

    public TimesheetController(TimesheetService timesheetService, TimesheetRepository timesheetRepository) {
        this.timesheetService = timesheetService;
        this.timesheetRepository = timesheetRepository;
    }

    @PutMapping("/{id}/valider")
    public ResponseEntity<?> validerTimesheet(@PathVariable String id, @RequestBody Consultant validateur) {
        try {

            Timesheet ts = timesheetRepository.findById(id)
                    .orElseThrow(() -> new Exception("Timesheet introuvable"));

            timesheetService.validerTimesheet(ts, validateur);
            return ResponseEntity.ok(ts);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}