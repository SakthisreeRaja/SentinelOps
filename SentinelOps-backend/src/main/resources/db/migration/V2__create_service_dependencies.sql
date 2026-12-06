CREATE TABLE service_dependencies (
    id UUID PRIMARY KEY,
    organisation_id UUID NOT NULL,
    service_id UUID NOT NULL,
    depends_on_service_id UUID NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL,

    CONSTRAINT fk_service_dependency_service
        FOREIGN KEY (service_id)
            REFERENCES service_definitions(id),

    CONSTRAINT fk_service_dependency_depends_on
        FOREIGN KEY (depends_on_service_id)
            REFERENCES service_definitions(id),

    CONSTRAINT uk_service_dependency_pair
        UNIQUE (service_id, depends_on_service_id),

    CONSTRAINT ck_service_dependency_no_self
        CHECK (service_id <> depends_on_service_id)
);

CREATE INDEX idx_service_dependency_org_depends_on
    ON service_dependencies (organisation_id, depends_on_service_id);