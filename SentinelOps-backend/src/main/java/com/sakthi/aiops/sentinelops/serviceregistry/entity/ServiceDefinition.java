package com.sakthi.aiops.sentinelops.serviceregistry.entity;

import com.sakthi.aiops.sentinelops.serviceregistry.enums.Criticality;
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

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "owner", nullable = false, length = 100)
    private String owner;

    @Enumerated(EnumType.STRING)
    @Column(name = "criticality", nullable = false)
    private Criticality criticality;

    @Column(name = "enabled", nullable = false)
    private boolean enabled;

    protected ServiceDefinition(){}

    public ServiceDefinition(
            UUID organisationId,
            String name,
            Criticality criticality,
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

    public Criticality getCriticality() {
        return criticality;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public UUID getOrganisationId() {
        return organisationId;
    }

}
