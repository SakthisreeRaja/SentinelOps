package com.sakthi.aiops.sentinelops.telemetry.entity;

import com.sakthi.aiops.sentinelops.telemetry.enums.EventType;
import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

@Entity
@Table(
        name = "telemetry_events",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_org_producer_event",
                        columnNames = {"organisation_id","producer_event_id"}
                )
        },
        indexes = {
                @Index(
                        name = "idx_telemetry_org_service_type_time",
                        columnList = "organisation_id, service_id, event_type, occurred_at"
                ),
                @Index(
                        name = "idx_telemetry_org_trace",
                        columnList = "organisation_id, trace_id"
                ),
                @Index(
                        name = "idx_telemetry_org_correlation",
                        columnList = "organisation_id, correlation_id"
                )
        }
)
public class TelemetryEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "producer_event_id", nullable = false, updatable = false, length = 100)
    private String producerEventId;

    @Column(name = "service_id", nullable = false)
    private UUID serviceId;

    @Column(name = "occurred_at", nullable = false)
    private Instant occurredAt;

    @Column(name = "received_at", nullable = false, updatable = false)
    private Instant receivedAt;

    @Enumerated(EnumType.STRING)
    @Column(name = "event_type", nullable = false, length = 20)
    private EventType eventType;

    @Column(name = "organisation_id", nullable = false)
    private UUID organisationId;

    @Column(name = "trace_id", length = 100)
    private String traceId;

    @Column(name = "correlation_id", length = 100)
    private String correlationId;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "payload", nullable = false, columnDefinition = "jsonb")
    private Map<String, Object> payload;

    @Column(name = "schema_version", nullable = false, length = 30)
    private String schemaVersion;

    protected TelemetryEvent(){}

    public TelemetryEvent(
            String producerEventId,
            UUID serviceId,
            UUID organisationId,
            Instant occurredAt,
            EventType eventType,
            String traceId,
            String correlationId,
            Map<String, Object> payload,
            String schemaVersion
    ){
        this.producerEventId = producerEventId;
        this.serviceId = serviceId;
        this.occurredAt = occurredAt;
        this.eventType = eventType;
        this.traceId = traceId;
        this.correlationId = correlationId;
        this.payload = payload;
        this.schemaVersion = schemaVersion;
        this.receivedAt = Instant.now();
        this.organisationId = organisationId;
    }

    public UUID getId() {
        return id;
    }

    public String getProducerEventId() {
        return producerEventId;
    }

    public UUID getServiceId() {
        return serviceId;
    }

    public UUID getOrganisationId(){
        return organisationId;
    }

    public Instant getOccurredAt() {
        return occurredAt;
    }

    public Instant getReceivedAt() {
        return receivedAt;
    }

    public EventType getEventType() {
        return eventType;
    }

    public String getTraceId() {
        return traceId;
    }

    public String getCorrelationId() {
        return correlationId;
    }

    public Map<String, Object> getPayload() {
        return payload;
    }

    public String getSchemaVersion() {
        return schemaVersion;
    }
}
