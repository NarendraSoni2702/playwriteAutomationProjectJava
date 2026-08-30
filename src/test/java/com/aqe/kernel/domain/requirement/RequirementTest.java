package com.aqe.kernel.domain.requirement;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import com.aqe.kernel.domain.requirement.Requirement;
import com.aqe.kernel.domain.requirement.BusinessRule;

class RequirementTest {

    @Test
    void newRequirementShouldContainProvidedValues() {

        Requirement requirement = new Requirement(
                "REQ-001",
                "Create customer"
        );

        assertEquals(
                "REQ-001",
                requirement.getId()
        );

        assertEquals(
                "Create customer",
                requirement.getTitle()
        );
    }

    @Test
    void requirementShouldAcceptBusinessRule() {

        Requirement requirement = new Requirement(
                "REQ-001",
                "Create customer"
        );

        BusinessRule rule = new BusinessRule(
                "BR-001",
                "Email must be unique"
        );

        requirement.addBusinessRule(rule);

        assertEquals(
                1,
                requirement.getBusinessRules().size()
        );

        assertEquals(
                rule,
                requirement.getBusinessRules().get(0)
        );
    }

    @Test
    void requirementShouldRejectDuplicateBusinessRuleId() {

        Requirement requirement = new Requirement(
                "REQ-001",
                "Create customer"
        );

        BusinessRule firstRule = new BusinessRule(
                "BR-001",
                "Email must be unique"
        );

        BusinessRule duplicateRule = new BusinessRule(
                "BR-001",
                "Email must be different"
        );

        requirement.addBusinessRule(firstRule);

        assertThrows(
                IllegalArgumentException.class,
                () -> requirement.addBusinessRule(duplicateRule)
        );
    }

    @Test
    void requirementShouldNotAllowDirectModificationOfBusinessRules() {

        Requirement requirement = new Requirement(
                "REQ-001",
                "Create customer"
        );

        BusinessRule rule = new BusinessRule(
                "BR-001",
                "Email must be unique"
        );

        requirement.addBusinessRule(rule);

        assertThrows(
                UnsupportedOperationException.class,
                () -> requirement.getBusinessRules().add(
                        new BusinessRule(
                                "BR-002",
                                "Customer must be active"
                        )
                )
        );

        assertEquals(
                1,
                requirement.getBusinessRules().size()
        );
    }

    @Test
    void requirementShouldRejectBlankId() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new Requirement(
                        "",
                        "Create customer"
                )
        );
    }

    @Test
    void requirementShouldRejectBlankTitle() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new Requirement(
                        "REQ-001",
                        ""
                )
        );
    }

    @Test
    void requirementShouldRejectNullId() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new Requirement(
                        null,
                        "Create customer"
                )
        );
    }

    @Test
    void requirementShouldRejectNullTitle() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new Requirement(
                        "REQ-001",
                        null
                )
        );
    }
}