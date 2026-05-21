package com.transformation.numerique.service;

import com.transformation.numerique.entity.*;
import com.transformation.numerique.repository.*;
import org.springframework.stereotype.Service;

import javax.tools.Diagnostic;
import java.math.BigDecimal;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class AffectationService {

    private final AffectationRepository affectationRepository;
    private final ConsultantRepository consultantRepository;
    private final MissionRepository missionRepository;

    public AffectationService(AffectationRepository affectationRepository,
                              ConsultantRepository consultantRepository,
                              MissionRepository missionRepository) {
        this.affectationRepository = affectationRepository;
        this.consultantRepository = consultantRepository;
        this.missionRepository = missionRepository;
    }
    public Affectation affecterConsultant(Affectation affectation) {

        Consultant consultant = consultantRepository.findByMatricule(affectation.getConsultant().getId())
                .orElseThrow(() -> new IllegalArgumentException("Consultant introuvable."));

        if (consultant.getGrade() == Grade.JUNIOR) {
            Diagnostic<Object> mission = null;
            List<Affectation> affectationsMission = affectationRepository.findByCodeMission(mission.getCode());

            boolean aUnReferentValide = affectationsMission.stream()
                    .anyMatch(a -> a.getConsultant().getGrade() == Grade.MANAGER || a.getConsultant().getGrade() == Grade.ASSOCIE);

            if (!aUnReferentValide) {
                throw new IllegalArgumentException("Un profil JUNIOR ne peut pas être affecté sur cette mission sans un MANAGER ou un ASSOCIÉ déjà présent comme référent.");
            }
        }


        return affectationRepository.save(affectation);
    }
}