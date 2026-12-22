package com.sakthi.aiops.sentinelops.serviceregistry.repository;

import com.sakthi.aiops.sentinelops.serviceregistry.entity.ServiceDependency;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ServiceDependencyRepository extends JpaRepository<ServiceDependency, UUID> {
    List<ServiceDependency> findByOrganisationIdAndServiceId(UUID organisationId, UUID serviceId);
    List<ServiceDependency> findByOrganisationIdAndDependsOnServiceId(UUID organisationId, UUID dependsOnServiceId);
    Optional<ServiceDependency> findByOrganisationIdAndServiceIdAndDependsOnServiceId( UUID organisationId, UUID serviceId, UUID dependsOnServiceId);
    boolean existsByOrganisationIdAndServiceIdAndDependsOnServiceId(UUID organisationId, UUID serviceId, UUID dependsOnServiceId);
}
