package com.sakthi.aiops.sentinelops.serviceregistry.service;

import com.sakthi.aiops.sentinelops.serviceregistry.entity.ServiceDefinition;
import com.sakthi.aiops.sentinelops.serviceregistry.enums.Criticality;
import com.sakthi.aiops.sentinelops.serviceregistry.repository.ServiceDefinitionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ServiceRegistryService {

    private final ServiceDefinitionRepository serviceDefinitionRepository;

    public ServiceRegistryService(ServiceDefinitionRepository serviceDefinitionRepository){
        this.serviceDefinitionRepository = serviceDefinitionRepository;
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

}
