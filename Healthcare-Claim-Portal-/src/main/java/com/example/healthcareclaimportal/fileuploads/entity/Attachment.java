package com.example.healthcareclaimportal.fileuploads.entity;

import com.example.healthcareclaimportal.constant.ModelDBConstant;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = ModelDBConstant.ATTACHMENT)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Attachment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String docName;        // stored file name
    private String realFileName;   // original file name
    private String docType;        // file extension
    private String absolutePath;   // absolute path on disk
    private String mimeType;
    private String labelName;
    private String portalVariableName;
    private String formPart;
    private String fieldIdentifier;
    private String uploadedBy;

    private Instant uploadedAt;
}
