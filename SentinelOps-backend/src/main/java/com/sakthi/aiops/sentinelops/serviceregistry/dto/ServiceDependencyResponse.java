package com.sakthi.aiops.sentinelops.serviceregistry.dto;

import java.time.Instant;
import java.util.UUID;

public record ServiceDependencyResponse(
        UUID id,
        UUID serviceId,
        UUID dependsOnServiceId,
        Instant createdAt
) {
}
