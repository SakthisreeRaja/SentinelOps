package com.sakthi.aiops.sentinelops.serviceregistry.entity;

import jakarta.persistence.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(
        name = "service_dependencies",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_service_dependency_pair",
                        columnNames = {"service_id", "depends_on_service_id"}
                )
        },
        check = {
                @CheckConstraint(
                        name = "ck_service_dependency_no_self",
                        constraint = "service_id <> depends_on_service_id"
                )
        },
        indexes = {
                @Index(
                        name = "idx_service_dependency_org_depends_on",
                        columnList = "organisation_id, depends_on_service_id"
                )
        }
)
public class ServiceDependency {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "organisation_id", nullable = false)
    private UUID organisationId;

    @Column(name = "service_id", nullable = false)
    private UUID serviceId;

    @Column(name = "depends_on_service_id", nullable = false)
    private UUID dependsOnServiceId;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    protected ServiceDependency(){}

    public ServiceDependency(
            UUID organisationId,
            UUID serviceId,
            UUID dependsOnServiceId
    ){
        this.organisationId = organisationId;
        this.serviceId = serviceId;
        this.dependsOnServiceId = dependsOnServiceId;
        this.createdAt = Instant.now();
    }

    public UUID getId() {
        return id;
    }

    public UUID getOrganisationId() {
        return organisationId;
    }

    public UUID getServiceId() {
        return serviceId;
    }

    public UUID getDependsOnServiceId() {
        return dependsOnServiceId;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

}
