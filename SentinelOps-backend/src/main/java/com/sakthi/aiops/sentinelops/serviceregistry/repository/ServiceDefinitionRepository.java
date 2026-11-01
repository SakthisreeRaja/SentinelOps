package com.sakthi.aiops.sentinelops.serviceregistry.repository;

import com.sakthi.aiops.sentinelops.serviceregistry.entity.ServiceDefinition;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ServiceDefinitionRepository extends JpaRepository<ServiceDefinition, UUID> {
    List<ServiceDefinition> findByOrganisationId(UUID organisationId);
    Optional<ServiceDefinition> findByIdAndOrganisationId(UUID id, UUID organisationId);
    boolean existsByOrganisationIdAndName(UUID organisationId, String name);
}
