package com.example.healthcareclaimportal.fileuploads.repo;

import com.example.healthcareclaimportal.fileuploads.entity.Attachment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AttachmentRepository extends JpaRepository<Attachment, Long> {
}

