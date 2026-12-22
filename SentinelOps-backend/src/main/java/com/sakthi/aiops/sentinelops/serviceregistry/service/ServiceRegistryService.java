package com.sakthi.aiops.sentinelops.serviceregistry.service;

import com.sakthi.aiops.sentinelops.serviceregistry.entity.ServiceDefinition;
import com.sakthi.aiops.sentinelops.serviceregistry.entity.ServiceDependency;
import com.sakthi.aiops.sentinelops.serviceregistry.enums.Criticality;
import com.sakthi.aiops.sentinelops.serviceregistry.repository.ServiceDefinitionRepository;
import com.sakthi.aiops.sentinelops.serviceregistry.repository.ServiceDependencyRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class ServiceRegistryService {

    private final ServiceDefinitionRepository serviceDefinitionRepository;
    private final ServiceDependencyRepository serviceDependencyRepository;

    public ServiceRegistryService(ServiceDefinitionRepository serviceDefinitionRepository,
                                  ServiceDependencyRepository serviceDependencyRepository){
        this.serviceDefinitionRepository = serviceDefinitionRepository;
        this.serviceDependencyRepository = serviceDependencyRepository;
    }


    public ServiceDefinition registerService(
            UUID organisationId,
            String name,
            Criticality criticality,
            String  owner
    ){
        if(serviceDefinitionRepository.existsByOrganisationIdAndName(
                organisationId, name
        )){
            throw new IllegalArgumentException("Service already registered with this name.");
        }
        ServiceDefinition serviceDefinition = new ServiceDefinition(
                organisationId,
                name,
                criticality,
                owner
        );
        return serviceDefinitionRepository.save(serviceDefinition);
    }

    public List<ServiceDefinition> getAllServices(UUID organisationId){
        return serviceDefinitionRepository.findByOrganisationId(organisationId);
    }

    public ServiceDefinition getService(
            UUID id, UUID organisationId
    ){
        return serviceDefinitionRepository
                .findByIdAndOrganisationId(id, organisationId)
                .orElseThrow(() -> new IllegalArgumentException("Service Not found"));
    }

    public ServiceDependency addDependency(
            UUID organisationId, UUID serviceId, UUID dependsOnServiceId
    ){
        if(serviceId.equals(dependsOnServiceId)) {
            throw new IllegalArgumentException("A service cannot depends on itself");
        }
        getService(serviceId, organisationId);
        getService(dependsOnServiceId, organisationId);
        if(serviceDependencyRepository.existsByOrganisationIdAndServiceIdAndDependsOnServiceId(
                organisationId, serviceId, dependsOnServiceId
        )) {
            throw new IllegalArgumentException("dependency cannot be created again for the same services");
        }
        ServiceDependency serviceDependency = new ServiceDependency(
                organisationId, serviceId, dependsOnServiceId
        );
        return serviceDependencyRepository.save(serviceDependency);
    }

    public List<ServiceDependency> getDependencies(
            UUID organisationId, UUID serviceId
    ){
        getService(serviceId, organisationId);
        return serviceDependencyRepository.findByOrganisationIdAndServiceId(
                organisationId, serviceId
        );
    }

    public List<ServiceDependency> getDependentServices(
            UUID organisationId, UUID serviceId
    ){
        getService(serviceId, organisationId);
        return serviceDependencyRepository.findByOrganisationIdAndDependsOnServiceId(
                organisationId, serviceId
        );
    }

    @Transactional
    public void removeDependency(
            UUID organisationId, UUID serviceId, UUID dependsOnServiceId
    ){
        ServiceDependency serviceDependency = serviceDependencyRepository
                .findByOrganisationIdAndServiceIdAndDependsOnServiceId(
                        organisationId, serviceId, dependsOnServiceId
                )
                .orElseThrow(() -> new IllegalArgumentException("Dependency Not Found"));
        serviceDependencyRepository.delete(serviceDependency);
    }

}
