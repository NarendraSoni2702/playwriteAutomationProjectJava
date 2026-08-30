package com.aqe.kernel.domain.specification;

import com.aqe.kernel.domain.model.DomainEntity;
import com.aqe.kernel.domain.requirement.Requirement;
import org.junit.jupiter.api.Test;
import com.aqe.kernel.domain.specification.Specification;
import com.aqe.kernel.domain.specification.SpecificationStatus;

import static org.junit.jupiter.api.Assertions.*;

class SpecificationTest {

    @Test
    void newSpecificationShouldStartAsDraft() {

        Requirement requirement = new Requirement(
                "REQ-001",
                "Create customer"
        );

        DomainEntity domainEntity = new DomainEntity(
                "Customer"
        );

        Specification specification = new Specification(
                "SPEC-001",
                "1.0",
                requirement,
                domainEntity
        );

        assertEquals(
                SpecificationStatus.DRAFT,
                specification.getStatus()
        );
    }

    @Test
    void validateShouldCreateNewSpecificationWithoutChangingOriginal() {

        Requirement requirement = new Requirement(
                "REQ-001",
                "Create customer"
        );

        DomainEntity domainEntity = new DomainEntity(
                "Customer"
        );

        Specification draft = new Specification(
                "SPEC-001",
                "1.0",
                requirement,
                domainEntity
        );

        Specification validated = draft.validate();

        assertEquals(
                SpecificationStatus.DRAFT,
                draft.getStatus()
        );

        assertEquals(
                SpecificationStatus.VALIDATED,
                validated.getStatus()
        );

        assertNotSame(draft, validated);
    }

    @Test
    void specificationShouldFollowCompleteImmutableLifecycle() {

        Requirement requirement = new Requirement(
                "REQ-001",
                "Create customer"
        );

        DomainEntity domainEntity = new DomainEntity(
                "Customer"
        );

        Specification draft = new Specification(
                "SPEC-001",
                "1.0",
                requirement,
                domainEntity
        );

        Specification validated = draft.validate();
        Specification approved = validated.approve();
        Specification active = approved.activate();
        Specification superseded = active.supersede();

        assertEquals(
                SpecificationStatus.DRAFT,
                draft.getStatus()
        );

        assertEquals(
                SpecificationStatus.VALIDATED,
                validated.getStatus()
        );

        assertEquals(
                SpecificationStatus.APPROVED,
                approved.getStatus()
        );

        assertEquals(
                SpecificationStatus.ACTIVE,
                active.getStatus()
        );

        assertEquals(
                SpecificationStatus.SUPERSEDED,
                superseded.getStatus()
        );

        assertNotSame(draft, validated);
        assertNotSame(validated, approved);
        assertNotSame(approved, active);
        assertNotSame(active, superseded);
    }

    @Test
    void specificationShouldRejectInvalidLifecycleTransitions() {

        Requirement requirement = new Requirement(
                "REQ-001",
                "Create customer"
        );

        DomainEntity domainEntity = new DomainEntity(
                "Customer"
        );

        Specification draft = new Specification(
                "SPEC-001",
                "1.0",
                requirement,
                domainEntity
        );

        assertThrows(
                IllegalStateException.class,
                () -> draft.approve()
        );
    }

    @Test
    void specificationShouldRejectOtherInvalidLifecycleTransitions() {

        Requirement requirement = new Requirement(
                "REQ-001",
                "Create customer"
        );

        DomainEntity domainEntity = new DomainEntity(
                "Customer"
        );

        Specification draft = new Specification(
                "SPEC-001",
                "1.0",
                requirement,
                domainEntity
        );

        Specification validated = draft.validate();

        Specification approved = validated.approve();

        assertThrows(
                IllegalStateException.class,
                () -> draft.activate()
        );

        assertThrows(
                IllegalStateException.class,
                () -> validated.activate()
        );

        assertThrows(
                IllegalStateException.class,
                () -> approved.supersede()
        );
    }
}