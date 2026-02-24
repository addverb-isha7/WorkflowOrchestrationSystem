package com.company.scannerworkflow.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WorkflowDefinition {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String workflowKey;

    private Integer version;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String bpmnXml;

    private Boolean isActive;
}