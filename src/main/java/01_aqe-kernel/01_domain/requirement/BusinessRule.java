package com.aqe.kernel.domain.requirement;

public class BusinessRule {

    private String id;
    private String description;

    public BusinessRule() {
    }

    public BusinessRule(String id, String description) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("BusinessRule id must not be blank");
        }

        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("BusinessRule description must not be blank");
        }

        this.id = id;
        this.description = description;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
    @Override
    public boolean equals(Object o) {

        if (this == o) {
            return true;
        }

        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        BusinessRule that = (BusinessRule) o;

        return id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}