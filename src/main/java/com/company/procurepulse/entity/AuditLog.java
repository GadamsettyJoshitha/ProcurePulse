package com.company.procurepulse.entity;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "audit_logs")
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "entity_name", nullable = false)
    private String entityName;

    @Column(name = "entity_id", nullable = false)
    private Long entityId;

    @Column(name = "action", nullable = false)
    private String action;

    @Column(name = "actor", nullable = false)
    private String actor;

    @Column(name = "at_time", nullable = false)
    private LocalDateTime atTime;

    @Column(name = "remarks")
    private String remarks;

    public void setEntityName(String entityName) { this.entityName = entityName; }
    public void setEntityId(Long entityId) { this.entityId = entityId; }
    public void setAction(String action) { this.action = action; }
    public void setActor(String actor) { this.actor = actor; }
    public void setAtTime(LocalDateTime atTime) { this.atTime = atTime; }
    public void setRemarks(String remarks) { this.remarks = remarks; }
}
