package com.sakthi.aiops.sentinelops.serviceregistry.dto;

import com.sakthi.aiops.sentinelops.serviceregistry.enums.Criticality;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ServiceRequest(
        @NotBlank(message = "Service name is required")
        @Size(max = 100, message = "Service name cannot exceed hundred characters")
        String name,
        @NotNull(message = "Criticality is required")
        Criticality criticality,
        @NotBlank(message = "Owner is required")
        @Size(max = 100, message = "Owner cannot exceed hundred characters")
        String owner
){}
