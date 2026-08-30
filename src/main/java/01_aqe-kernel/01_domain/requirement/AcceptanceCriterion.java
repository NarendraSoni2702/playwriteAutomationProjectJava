package com.aqe.kernel.domain.requirement;

public class AcceptanceCriterion {

    private String id;
    private String given;
    private String when;
    private String then;

    public AcceptanceCriterion() {
    }

    public AcceptanceCriterion(
            String id,
            String given,
            String when,
            String then) {

        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException(
                    "AcceptanceCriterion id must not be blank");
        }

        if (given == null || given.isBlank()) {
            throw new IllegalArgumentException(
                    "AcceptanceCriterion given must not be blank");
        }

        if (when == null || when.isBlank()) {
            throw new IllegalArgumentException(
                    "AcceptanceCriterion when must not be blank");
        }

        if (then == null || then.isBlank()) {
            throw new IllegalArgumentException(
                    "AcceptanceCriterion then must not be blank");
        }

        this.id = id;
        this.given = given;
        this.when = when;
        this.then = then;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getGiven() {
        return given;
    }

    public void setGiven(String given) {
        this.given = given;
    }

    public String getWhen() {
        return when;
    }

    public void setWhen(String when) {
        this.when = when;
    }

    public String getThen() {
        return then;
    }

    public void setThen(String then) {
        this.then = then;
    }

    @Override
    public boolean equals(Object o) {

        if (this == o) {
            return true;
        }

        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        AcceptanceCriterion that = (AcceptanceCriterion) o;

        return id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}