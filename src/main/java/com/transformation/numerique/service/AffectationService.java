package com.transformation.numerique.service;

import com.transformation.numerique.entity.Affectation;
import com.transformation.numerique.entity.Consultant;
import com.transformation.numerique.entity.Grade;
import com.transformation.numerique.entity.Mission;
import com.transformation.numerique.repository.AffectationRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class AffectationService {

    private final AffectationRepository affectationRepository;

    public AffectationService(AffectationRepository affectationRepository) {
        this.affectationRepository = affectationRepository;
    }

    /**
     * F1 — Affectation d'un consultant à une mission avec validations métier
     */
    public Affectation affecterConsultant(Affectation affectation) {
        Consultant consultant = affectation.getConsultant();
        Mission mission = affectation.getMission();

        if (consultant == null || mission == null) {
            throw new IllegalArgumentException("Le consultant et la mission doivent être valides.");
        }

        // --- RÈGLE 1 : Validation du TJM Négocié (Minimum 80% du TJM par défaut) ---
        BigDecimal tjmDefaut = BigDecimal.valueOf(consultant.getGrade().getTjmDefaut());
        BigDecimal tjmMinimum = tjmDefaut.multiply(BigDecimal.valueOf(0.8));

        if (affectation.getTjmNegocie().compareTo(tjmMinimum) < 0) {
            throw new IllegalArgumentException("Le TJM négocié ne peut pas être inférieur à 80% du TJM par défaut du grade "
                    + consultant.getGrade() + " (" + tjmMinimum + " MGA).");
        }

        // --- RÈGLE 2 : Non-dépassement des 100% de charge sur la période ---
        long joursOuvresDisponibles = ChronoUnit.DAYS.between(mission.getDateDebut(), mission.getDateFinPrevue());

        // On récupère toutes les affectations existantes de ce consultant
        List<Affectation> affectationsConsultant = affectationRepository.findByConsultantId((Long) consultant.getId());

        int totalJoursPrevus = affectationsConsultant.stream()
                .mapToInt(Affectation::getJoursPrevus)
                .sum();

        if ((totalJoursPrevus + affectation.getJoursPrevus()) > joursOuvresDisponibles) {
            throw new IllegalStateException("Le consultant " + consultant.getNom() + " dépasse 100% de sa charge sur la période ("
                    + (totalJoursPrevus + affectation.getJoursPrevus()) + " jours prévus sur " + joursOuvresDisponibles + " jours disponibles).");
        }

        // --- RÈGLE 3 & 4 : Compatibilité des grades et présence d'un Manager/Associé référent ---
        List<Affectation> affectationsMission = affectationRepository.findByCodeMission(mission.getCode());

        // On vérifie si la mission a déjà un référent ou si le consultant actuel sera le référent
        boolean aDejaUnReferent = affectationsMission.stream()
                .anyMatch(a -> a.getConsultant().getGrade() == Grade.MANAGER || a.getConsultant().getGrade() == Grade.ASSOCIE);

        boolean leConsultantActuelEstReferent = (consultant.getGrade() == Grade.MANAGER || consultant.getGrade() == Grade.ASSOCIE);

        // Si un Junior essaie d'intégrer une mission sans qu'aucun manager/associé ne soit encore affecté ou prévu comme référent
        if (consultant.getGrade() == Grade.JUNIOR && !aDejaUnReferent && !leConsultantActuelEstReferent) {
            // Note : Pour permettre la flexibilité, on peut accepter l'affectation mais un avertissement/blocage
            // final aura lieu si la mission est clôturée sans référent.
            // Si la règle est stricte dès l'affectation :
            throw new IllegalStateException("Un profil JUNIOR ne peut pas être affecté à une mission n'ayant pas encore de Manager ou Associé référent.");
        }

        // Enregistrement de l'affectation dans le dépôt si toutes les conditions sont respectées
        return affectationRepository.save(affectation);
    }

    /**
     * Permet de vérifier à tout moment si une mission respecte la clause obligatoire du référent
     */
    public boolean validerStructureEquipeMission(String codeMission) {
        List<Affectation> affectations = affectationRepository.findByCodeMission(codeMission);
        return affectations.stream()
                .anyMatch(a -> a.getConsultant().getGrade() == Grade.MANAGER || a.getConsultant().getGrade() == Grade.ASSOCIE);
    }
}