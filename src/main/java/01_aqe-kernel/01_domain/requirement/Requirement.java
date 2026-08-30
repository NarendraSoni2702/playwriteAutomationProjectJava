package com.aqe.kernel.domain.requirement;

import java.util.ArrayList;
import java.util.List;

public class Requirement {

    private String id;
    private String title;

    private List<BusinessRule> businessRules = new ArrayList<>();
    private List<AcceptanceCriterion> acceptanceCriteria = new ArrayList<>();

    public Requirement() {
    }

    public Requirement(String id, String title) {

        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException(
                    "Requirement id must not be blank");
        }

        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException(
                    "Requirement title must not be blank");
        }

        this.id = id;
        this.title = title;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<BusinessRule> getBusinessRules() {
        return List.copyOf(businessRules);
    }

    public List<AcceptanceCriterion> getAcceptanceCriteria() {
        return List.copyOf(acceptanceCriteria);
    }

    public void addBusinessRule(BusinessRule businessRule) {

        if (businessRule == null) {
            throw new IllegalArgumentException(
                    "BusinessRule must not be null");
        }

        boolean alreadyExists = businessRules.stream()
                .anyMatch(rule -> rule.getId().equals(businessRule.getId()));

        if (alreadyExists) {
            throw new IllegalArgumentException(
                    "BusinessRule id already exists: "
                            + businessRule.getId());
        }

        this.businessRules.add(businessRule);
    }

    public void addAcceptanceCriterion(
            AcceptanceCriterion acceptanceCriterion) {

        if (acceptanceCriterion == null) {
            throw new IllegalArgumentException(
                    "AcceptanceCriterion must not be null");
        }

        boolean alreadyExists = acceptanceCriteria.stream()
                .anyMatch(
                        criterion ->
                                criterion.getId()
                                        .equals(acceptanceCriterion.getId())
                );

        if (alreadyExists) {
            throw new IllegalArgumentException(
                    "AcceptanceCriterion id already exists: "
                            + acceptanceCriterion.getId());
        }

        this.acceptanceCriteria.add(acceptanceCriterion);
    }

    @Override
    public boolean equals(Object o) {

        if (this == o) {
            return true;
        }

        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        Requirement that = (Requirement) o;

        return id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}