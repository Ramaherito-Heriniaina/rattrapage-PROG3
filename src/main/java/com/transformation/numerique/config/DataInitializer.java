package com.transformation.numerique.config;

import com.transformation.numerique.entity.*;
import com.transformation.numerique.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;

@Component
public class DataInitializer implements CommandLineRunner {

    private final ConsultantRepository consultantRepository;
    private final ClientRepository clientRepository;
    private final MissionRepository missionRepository;
    private final AffectationRepository affectationRepository;

    public DataInitializer(ConsultantRepository consultantRepository, ClientRepository clientRepository,
                           MissionRepository missionRepository, AffectationRepository affectationRepository) {
        this.consultantRepository = consultantRepository;
        this.clientRepository = clientRepository;
        this.missionRepository = missionRepository;
        this.affectationRepository = affectationRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // 1. CHARGEMENT DES CONSULTANTS
        Consultant c1 = new Consultant("c-001", "Consul 1", Grade.ASSOCIE, LocalDate.parse("2018-03-15")); // PARTNER / ASSOCIE
        Consultant c2 = new Consultant("c-002", "Consul 2", Grade.MANAGER, LocalDate.parse("2019-06-01"));
        Consultant c3 = new Consultant("c-003", "Consul 3", Grade.MANAGER, LocalDate.parse("2020-01-10"));
        Consultant c4 = new Consultant("c-004", "Consul 4", Grade.SENIOR, LocalDate.parse("2021-04-22"));
        Consultant c5 = new Consultant("c-005", "Consul 5", Grade.SENIOR, LocalDate.parse("2021-09-05"));
        Consultant c6 = new Consultant("c-006", "Consul 6", Grade.SENIOR, LocalDate.parse("2022-02-14"));
        Consultant c7 = new Consultant("c-007", "Consul 7", Grade.JUNIOR, LocalDate.parse("2025-01-06"));
        Consultant c8 = new Consultant("c-008", "Consul 8", Grade.JUNIOR, LocalDate.parse("2025-08-18"));

        consultantRepository.save(c1); consultantRepository.save(c2); consultantRepository.save(c3);
        consultantRepository.save(c4); consultantRepository.save(c5); consultantRepository.save(c6);
        consultantRepository.save(c7); consultantRepository.save(c8);

        // 2. CHARGEMENT DES CLIENTS
        Client cl1 = new Client("cl-001", "BNI Madagascar", "BANQUE", "contact@bni.example");
        Client cl2 = new Client("cl-002", "Yas", "TELECOM", "b2b@yas.example");
        Client cl3 = new Client("cl-003", "Ambatovy Minerals", "INDUSTRIE", "it@ambatovy.example");
        Client cl4 = new Client("cl-004", "Supermarché Leader", "DISTRIBUTION", "dsi@leader.example");

        clientRepository.save(cl1); clientRepository.save(cl2); clientRepository.save(cl3); clientRepository.save(cl4);

        // 3. CHARGEMENT DES MISSIONS
        Mission m1 = new Mission("m-001", "Modernisation du core banking", LocalDate.parse("2026-03-01"), LocalDate.parse("2026-08-31"), null, StatutMission.EN_COURS, cl1.getId());
        Mission m2 = new Mission("m-002", "Audit de la plateforme mobile money", LocalDate.parse("2026-04-15"), LocalDate.parse("2026-06-30"), null, StatutMission.EN_COURS, cl1.getId());
        Mission m3 = new Mission("m-003", "Refonte de la supervision réseau", LocalDate.parse("2026-02-01"), LocalDate.parse("2026-05-31"), null, StatutMission.EN_COURS, cl2.getId());
        Mission m4 = new Mission("m-004", "Déploiement SAP phase 2", LocalDate.parse("2026-01-15"), LocalDate.parse("2026-12-15"), null, StatutMission.EN_COURS, cl3.getId());
        Mission m5 = new Mission("m-005", "Intégration des caisses (POS)", LocalDate.parse("2026-05-01"), LocalDate.parse("2026-07-31"), null, StatutMission.EN_COURS, cl4.getId());
        Mission m6 = new Mission("m-006", "Lancement de la plateforme e-commerce", LocalDate.parse("2026-09-01"), LocalDate.parse("2027-02-28"), null, StatutMission.EN_COURS, cl4.getId());

        missionRepository.save(m1); missionRepository.save(m2); missionRepository.save(m3);
        missionRepository.save(m4); missionRepository.save(m5); missionRepository.save(m6);

        // 4. CHARGEMENT DES AFFECTATIONS (Cas nominaux et limites de l'énoncé)
        // Note : On passe directement par le repository pour insérer le jeu initial afin de ne pas déclencher
        // les exceptions de validation de notre AffectationService lors de l'init des cas "surchargés" voulus par le sujet.
        affectationRepository.save(new Affectation(m1, c1, BigDecimal.valueOf(1800000), 30));
        affectationRepository.save(new Affectation(m1, c4, BigDecimal.valueOf(700000), 90));
        affectationRepository.save(new Affectation(m1, c7, BigDecimal.valueOf(400000), 100));

        affectationRepository.save(new Affectation(m2, c2, BigDecimal.valueOf(1100000), 50));
        affectationRepository.save(new Affectation(m2, c5, BigDecimal.valueOf(720000), 50)); // c-005 première affectation active en mai

        affectationRepository.save(new Affectation(m3, c3, BigDecimal.valueOf(1100000), 60));
        affectationRepository.save(new Affectation(m3, c5, BigDecimal.valueOf(700000), 80)); // c-005 en chevauchement complet (Surcharge !)
        affectationRepository.save(new Affectation(m3, c6, BigDecimal.valueOf(650000), 60));

        affectationRepository.save(new Affectation(m4, c2, BigDecimal.valueOf(1150000), 200));
        affectationRepository.save(new Affectation(m4, c6, BigDecimal.valueOf(700000), 180));

        affectationRepository.save(new Affectation(m5, c3, BigDecimal.valueOf(1100000), 40));
        affectationRepository.save(new Affectation(m5, c8, BigDecimal.valueOf(320000), 60)); // c-008 Junior à exactement 80% de 400 000 MGA

        System.out.println(">> [TechAdvisor] Jeu de données de test chargé avec succès en mémoire !");
    }
}