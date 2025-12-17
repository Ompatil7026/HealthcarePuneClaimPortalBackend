package com.example.healthcareclaimportal.fileuploads.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AttachmentDTO {
    private Long id;
    private String docName;
    private String realFileName;
    private String docType;
    private String absolutePath;
    private String mimeType;
    private String labelName;
    private String portalVariableName;
    private String formPart;
    private String fieldIdentifier;
    private String uploadedBy;
    private Instant uploadedAt;
}

