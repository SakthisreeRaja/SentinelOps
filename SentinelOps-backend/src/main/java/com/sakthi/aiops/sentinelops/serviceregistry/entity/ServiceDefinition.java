package com.sakthi.aiops.sentinelops.serviceregistry.entity;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(
        name = "service_definitions",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_org_service_name",
                        columnNames = {
                                "organisation_id", "name"
                        }
                )
        }
)
public class ServiceDefinition {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "organisation_id", nullable = false)
    private UUID organisationId;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "criticality", nullable = false)
    private String criticality;

    @Column(name = "owner", nullable = false)
    private String owner;

    @Column(name = "enabled", nullable = false)
    private boolean enabled;

    protected ServiceDefinition(){}

    public ServiceDefinition(
            UUID organisationId,
            String name,
            String criticality,
            String owner
    ){
        this.organisationId = organisationId;
        this.name = name;
        this.criticality = criticality;
        this.owner = owner;
        this.enabled = true;
    }
    public boolean isEnabled() {
        return enabled;
    }

    public String getOwner() {
        return owner;
    }

    public String getCriticality() {
        return criticality;
    }

    public String getName() {
        return name;
    }

    public UUID getOrganisationId() {
        return organisationId;
    }

}
