package com.transformation.numerique.repository;

import com.transformation.numerique.entity.Mission;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class MissionRepository {
    private final List<Mission> missions = new ArrayList<>();

    public List<Mission> findAll() {
        return missions;
    }

    public Optional<Mission> findByCode(String code) {
        return missions.stream()
                .filter(m -> m.getCode().equals(code))
                .findFirst();
    }

    public Mission save(Mission mission) {
        missions.add(mission);
        return mission;
    }


}