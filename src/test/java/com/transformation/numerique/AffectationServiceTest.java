package com.transformation.numerique;

import com.transformation.numerique.entity.*;
import com.transformation.numerique.repository.AffectationRepository;
import com.transformation.numerique.service.AffectationService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AffectationServiceTest {

    private AffectationRepository affectationRepository;
    private AffectationService affectationService;

    private Mission missionCourte;
    private Consultant consultantJunior;
    private Consultant consultantManager;

    @BeforeEach
    void setUp() {
        // Initialisation manuelle car on utilise des listes en mémoire (pas besoin de charger tout Spring)
        affectationRepository = new AffectationRepository();
        affectationService = new AffectationService(affectationRepository);

        // Données de test
        missionCourte = new Mission("M001", "Dev Web", LocalDate.now(), LocalDate.now().plusDays(10), null, StatutMission.EN_COURS, 1);

        // Simulez vos entités Consultant (ajustez le constructeur selon votre code exact)
        consultantJunior = new Consultant();
        consultantJunior.setId(1L);
        consultantJunior.setNom("Raza");
        consultantJunior.setGrade(Grade.JUNIOR);

        consultantManager = new Consultant();
        consultantManager.setId(2L);
        consultantManager.setNom("Randria");
        consultantManager.setGrade(Grade.MANAGER);
    }

    @Test
    void testValidationTjmInferieurA80Pourcent_DevraitLeverUneException() {
        // TJM par défaut Junior = 75 000. 80% = 60 000. On teste avec 50 000.
        Affectation mauvaiseAffectation = new Affectation(missionCourte, consultantJunior, BigDecimal.valueOf(50000), 5);

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            affectationService.affecterConsultant(mauvaiseAffectation);
        });

        assertTrue(exception.getMessage().contains("Le TJM négocié ne peut pas être inférieur"));
    }

    @Test
    void testValidationSurchargeConsultant_DevraitLeverUneException() {
        // La mission dure 10 jours. On essaie d'affecter le consultant pour 12 jours.
        Affectation affectationSurchargee = new Affectation(missionCourte, consultantManager, BigDecimal.valueOf(1000000), 12);

        Exception exception = assertThrows(IllegalStateException.class, () -> {
            affectationService.affecterConsultant(affectationSurchargee);
        });

        assertTrue(exception.getMessage().contains("dépasse 100% de sa charge"));
    }

    @Test
    void testAffectationJuniorSansManagerReferent_DevraitLeverUneException() {
        // On essaie d'affecter un junior alors que la mission n'a aucun manager ou associé référent
        Affectation affectationJuniorSeul = new Affectation(missionCourte, consultantJunior, BigDecimal.valueOf(70000), 5);

        Exception exception = assertThrows(IllegalStateException.class, () -> {
            affectationService.affecterConsultant(affectationJuniorSeul);
        });

        assertTrue(exception.getMessage().contains("ne peut pas être affecté à une mission n'ayant pas encore de Manager"));
    }

    @Test
    void testAffectationValide_DevraitReussir() {
        // 1. On affecte d'abord le Manager comme référent (TJM OK, charge 5 jours sur 10)
        Affectation affManager = new Affectation(missionCourte, consultantManager, BigDecimal.valueOf(1000000), 5);
        assertNotNull(affectationService.affecterConsultant(affManager));

        // 2. Maintenant le Junior peut être affecté car le manager est présent !
        Affectation affJunior = new Affectation(missionCourte, consultantJunior, BigDecimal.valueOf(70000), 4);
        assertNotNull(affectationService.affecterConsultant(affJunior));

        // Vérification que les deux sont bien enregistrés
        List<Affectation> affectations = affectationRepository.findAll();
        assertEquals(2, affectations.size());
    }
}
