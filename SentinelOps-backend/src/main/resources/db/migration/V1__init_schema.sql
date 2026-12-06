
-- 1. Service definitions
CREATE TABLE service_definitions (
                                     id UUID PRIMARY KEY,
                                     organisation_id UUID NOT NULL,
                                     name VARCHAR(100) NOT NULL,
                                     owner VARCHAR(100) NOT NULL,
                                     criticality VARCHAR(255) NOT NULL,
                                     enabled BOOLEAN NOT NULL,

                                     CONSTRAINT uk_org_service_name
                                         UNIQUE (organisation_id, name)
);


-- 2. Telemetry events
CREATE TABLE telemetry_events (
                                  id UUID PRIMARY KEY,
                                  producer_event_id VARCHAR(100) NOT NULL,
                                  service_id UUID NOT NULL,
                                  occurred_at TIMESTAMP WITH TIME ZONE NOT NULL,
                                  received_at TIMESTAMP WITH TIME ZONE NOT NULL,
                                  event_type VARCHAR(20) NOT NULL,
                                  organisation_id UUID NOT NULL,
                                  trace_id VARCHAR(100),
                                  correlation_id VARCHAR(100),
                                  payload JSONB NOT NULL,
                                  schema_version VARCHAR(30) NOT NULL,

                                  CONSTRAINT uk_org_producer_event
                                      UNIQUE (organisation_id, producer_event_id)
);


-- 3. Telemetry indexes
CREATE INDEX idx_telemetry_org_service_type_time
    ON telemetry_events (
                         organisation_id,
                         service_id,
                         event_type,
                         occurred_at
        );

CREATE INDEX idx_telemetry_org_trace
    ON telemetry_events (
                         organisation_id,
                         trace_id
        );

CREATE INDEX idx_telemetry_org_correlation
    ON telemetry_events (
                         organisation_id,
                         correlation_id
        );
