package com.transformation.numerique.repository;

import com.transformation.numerique.entity.Timesheet;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class TimesheetRepository {
    private final List<Timesheet> timesheets = new ArrayList<>();

    public List<Timesheet> findAll() {
        return timesheets;
    }

    public Optional<Timesheet> findById(String id) {
        return timesheets.stream().filter(t -> t.getId().equals(id)).findFirst();
    }

    public Timesheet save(Timesheet timesheet) {
        this.findById(timesheet.getId()).ifPresent(timesheets::remove);
        timesheets.add(timesheet);
        return timesheet;
    }
}