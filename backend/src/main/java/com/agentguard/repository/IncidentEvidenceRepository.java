
package com.agentguard.repository;

import com.agentguard.model.IncidentEvidence;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface IncidentEvidenceRepository
        extends JpaRepository<IncidentEvidence, UUID> {

    List<IncidentEvidence> findByIncident_IncidentId(UUID incidentId);

}
