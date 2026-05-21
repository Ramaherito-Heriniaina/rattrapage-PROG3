package com.transformation.numerique.service;

import com.transformation.numerique.entity.*;
import com.transformation.numerique.repository.*;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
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

    public Affectation affecterConsultant(Affectation affectation) throws Exception {
        Consultant consultant = consultantRepository.findById(affectation.getConsultant().getId())
                .orElseThrow(() -> new IllegalArgumentException("Consultant introuvable"));

        Mission mission = missionRepository.findById(affectation.getMission().getId())
                .orElseThrow(() -> new IllegalArgumentException("Mission introuvable"));

        // Conversion sécurisée du grade
        Grade gradeConsultant = Grade.valueOf(consultant.getGrade());

        // 1. Validation TJM
        BigDecimal reference = getTjmReference(gradeConsultant);
        BigDecimal seuilMinimal = reference.multiply(new BigDecimal("0.8"));
        if (affectation.getTjmNegocie().compareTo(seuilMinimal) < 0) {
            throw new Exception("TJM trop bas : minimum 80% du TJM de référence");
        }

        // 2. Validation Grade
        List<Affectation> list = affectationRepository.findByMissionId(mission.getId());
        if (gradeConsultant == Grade.JUNIOR) {
            boolean refPresent = list.stream().anyMatch(a -> {
                Grade g = Grade.valueOf(a.getConsultant().getGrade());
                return g == Grade.MANAGER || g == Grade.ASSOCIE;
            });
            if (!refPresent) {
                throw new Exception("Profil JUNIOR nécessite un MANAGER ou ASSOCIÉ déjà présent");
            }
        }

        // 3. Validation Charge
        int chargeActuelle = list.stream().mapToInt(Affectation::getJoursPrevus).sum();
        if (chargeActuelle + affectation.getJoursPrevus() > 100) {
            throw new Exception("Surcharge : le consultant dépasse 100% de charge");
        }

        return affectationRepository.save(affectation);
    }

    private BigDecimal getTjmReference(Grade grade) {
        switch (grade) {
            case JUNIOR: return new BigDecimal("400000");
            case SENIOR: return new BigDecimal("800000");
            case MANAGER: return new BigDecimal("1200000");
            case ASSOCIE: return new BigDecimal("2000000");
            default: return BigDecimal.ZERO;
        }
    }
}