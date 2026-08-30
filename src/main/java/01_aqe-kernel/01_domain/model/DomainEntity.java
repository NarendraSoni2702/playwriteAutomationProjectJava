package com.aqe.kernel.domain.model;

public class DomainEntity {

    private String name;

    public DomainEntity() {
    }

    public DomainEntity(String name) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    "DomainEntity name must not be blank");
        }

        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {

        if (this == o) {
            return true;
        }

        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        DomainEntity that = (DomainEntity) o;

        return name.equals(that.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }
}