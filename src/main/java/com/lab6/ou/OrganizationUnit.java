package com.lab6.ou;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "organization_unit")
public class OrganizationUnit {

    @Id
    @Column(name = "unit_id")
    @NotBlank
    private String unitId;

    @NotBlank
    @Size(max = 100)
    private String name;

    @Size(max = 400)
    private String description;

    // getters & setters
    public String getUnitId() { return unitId; }
    public void setUnitId(String unitId) { this.unitId = unitId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
