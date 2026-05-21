package com.transformation.numerique.config;

import com.transformation.numerique.entity.*;
import com.transformation.numerique.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.time.LocalDate;
import java.math.BigDecimal;

@Component
public class DataInitializer {

    private final ConsultantRepository consultantRepo;
    private final ClientRepository clientRepo;
    private final MissionRepository missionRepo;
    private final AffectationRepository affectationRepo;

    public DataInitializer(ConsultantRepository cr, ClientRepository clr, MissionRepository mr, AffectationRepository ar) {
        this.consultantRepo = cr;
        this.clientRepo = clr;
        this.missionRepo = mr;
        this.affectationRepo = ar;
    }


}