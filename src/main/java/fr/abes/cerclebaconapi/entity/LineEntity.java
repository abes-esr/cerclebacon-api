package fr.abes.cerclebaconapi.entity;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import org.hibernate.annotations.Immutable;

@Entity
@Table(name = "BACON_SIMPLE_MV", schema = "BACON")
@Immutable
@Getter
public class LineEntity {
    @EmbeddedId
    private BaconSimpleMvId id;
}