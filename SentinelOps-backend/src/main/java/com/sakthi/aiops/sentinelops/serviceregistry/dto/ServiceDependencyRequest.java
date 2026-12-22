package com.sakthi.aiops.sentinelops.serviceregistry.dto;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record ServiceDependencyRequest(

        @NotNull(message = "Service ID is required")
        UUID serviceId,

        @NotNull(message = "Dependency service ID is required")
        UUID dependsOnServiceId
) {
}
