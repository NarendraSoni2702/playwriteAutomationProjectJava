package com.aqe.kernel.domain.specification;

import com.aqe.kernel.domain.model.DomainEntity;
import com.aqe.kernel.domain.requirement.Requirement;

public class Specification {

    private final String id;
    private final String version;
    private final SpecificationStatus status;

    private final Requirement requirement;
    private final DomainEntity domainEntity;



    public Specification(
            String id,
            String version,
            Requirement requirement,
            DomainEntity domainEntity) {

        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException(
                    "Specification id must not be blank");
        }

        if (version == null || version.isBlank()) {
            throw new IllegalArgumentException(
                    "Specification version must not be blank");
        }

        if (requirement == null) {
            throw new IllegalArgumentException(
                    "Specification requirement must not be null");
        }

        if (domainEntity == null) {
            throw new IllegalArgumentException(
                    "Specification domainEntity must not be null");
        }

        this.id = id;
        this.version = version;
        this.requirement = requirement;
        this.domainEntity = domainEntity;
        this.status = SpecificationStatus.DRAFT;
    }

    private Specification(
            String id,
            String version,
            Requirement requirement,
            DomainEntity domainEntity,
            SpecificationStatus status) {

        this.id = id;
        this.version = version;
        this.requirement = requirement;
        this.domainEntity = domainEntity;
        this.status = status;
    }

    public String getId() {
        return id;
    }
    public String getVersion() {
        return version;
    }

    public Requirement getRequirement() {
        return requirement;
    }
    public DomainEntity getDomainEntity() {
        return domainEntity;
    }
    public SpecificationStatus getStatus() {
        return status;
    }
    public Specification validate() {

        if (this.status != SpecificationStatus.DRAFT) {
            throw new IllegalStateException(
                    "Only DRAFT specification can be validated");
        }

        return new Specification(
                this.id,
                this.version,
                this.requirement,
                this.domainEntity,
                SpecificationStatus.VALIDATED
        );
    }

    public Specification approve() {

        if (this.status != SpecificationStatus.VALIDATED) {
            throw new IllegalStateException(
                    "Only VALIDATED specification can be approved");
        }

        return new Specification(
                this.id,
                this.version,
                this.requirement,
                this.domainEntity,
                SpecificationStatus.APPROVED
        );
    }

    public Specification activate() {

        if (this.status != SpecificationStatus.APPROVED) {
            throw new IllegalStateException(
                    "Only APPROVED specification can be activated");
        }

        return new Specification(
                this.id,
                this.version,
                this.requirement,
                this.domainEntity,
                SpecificationStatus.ACTIVE
        );
    }

    public Specification supersede() {

        if (this.status != SpecificationStatus.ACTIVE) {
            throw new IllegalStateException(
                    "Only ACTIVE specification can be superseded");
        }

        return new Specification(
                this.id,
                this.version,
                this.requirement,
                this.domainEntity,
                SpecificationStatus.SUPERSEDED
        );
    }

    @Override
    public boolean equals(Object o) {

        if (this == o) {
            return true;
        }

        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        Specification that = (Specification) o;

        return id.equals(that.id)
                && version.equals(that.version);
    }

    @Override
    public int hashCode() {
        return 31 * id.hashCode() + version.hashCode();
    }
}