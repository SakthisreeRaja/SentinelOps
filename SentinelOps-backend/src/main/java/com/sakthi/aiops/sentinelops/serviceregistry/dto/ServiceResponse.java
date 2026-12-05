package com.sakthi.aiops.sentinelops.serviceregistry.dto;

import com.sakthi.aiops.sentinelops.serviceregistry.enums.Criticality;
import java.util.UUID;

public record ServiceResponse(
        UUID id,
        String name,
        Criticality criticality,
        String owner,
        boolean enablled
){}
