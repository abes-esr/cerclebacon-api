package fr.abes.cerclebaconapi.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.time.LocalDate;

@Embeddable
public record BaconSimpleMvId(
        @Column(name = "LINES") Integer lines,
        @Column(name = "PROVIDER_PACKAGE_IDT_PROVIDER") Integer providerPackageIdtProvider,
        @Column(name = "PROVIDER_PACKAGE_PACKAGE") String providerPackagePackage,
        @Column(name = "PROVIDER_PACKAGE_DATE_P") LocalDate providerPackageDateP
) implements Serializable {}
