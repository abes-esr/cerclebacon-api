package fr.abes.cerclebaconapi.repository;

import fr.abes.cerclebaconapi.entity.BaconSimpleMvId;
import fr.abes.cerclebaconapi.entity.LineEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LineRepository extends JpaRepository<LineEntity, BaconSimpleMvId> {
}
