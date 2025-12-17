package com.example.healthcareclaimportal.fileuploads.entity;

import com.example.healthcareclaimportal.constant.ExceptionConstant;
import com.example.healthcareclaimportal.fileuploads.dto.AttachmentDTO;
import com.example.healthcareclaimportal.fileuploads.repo.AttachmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.time.Instant;

@Service
@RequiredArgsConstructor
public class AttachmentService {

    private final AttachmentRepository attachmentRepository;

    private final Path uploadDir = Paths.get("uploads"); // store in project/uploads

    private static final long MAX_FILE_SIZE = 5 * 1024 * 1024; // 5 MB
    private static final String[] ALLOWED_TYPES = {"pdf", "jpg", "jpeg", "png"};

    // Upload file
    public AttachmentDTO uploadFile(MultipartFile file, String uploadedBy,
                                    String labelName, String portalVariableName,
                                    String formPart, String fieldIdentifier) throws IOException {

        validateFile(file);

        if (!Files.exists(uploadDir)) {
            Files.createDirectories(uploadDir);
        }

        String originalFileName = StringUtils.cleanPath(file.getOriginalFilename());
        String extension = getFileExtension(originalFileName);
        String storedFileName = System.currentTimeMillis() + "." + extension;
        Path targetLocation = uploadDir.resolve(storedFileName);
        Files.copy(file.getInputStream(), targetLocation, StandardCopyOption.REPLACE_EXISTING);

        Attachment attachment = Attachment.builder()
                .docName(storedFileName)
                .realFileName(originalFileName)
                .docType(extension)
                .absolutePath(targetLocation.toAbsolutePath().toString())
                .mimeType(file.getContentType())
                .labelName(labelName)
                .portalVariableName(portalVariableName)
                .formPart(formPart)
                .fieldIdentifier(fieldIdentifier)
                .uploadedBy(uploadedBy)
                .uploadedAt(Instant.now())
                .build();

        attachmentRepository.save(attachment);

        return mapToDTO(attachment);
    }

    // Fetch attachment by ID
    public AttachmentDTO getAttachment(Long id) {
        Attachment attachment = attachmentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(ExceptionConstant.ATTACHMENT_NOT_FOUND + id));
        return mapToDTO(attachment);
    }

    // Delete attachment by ID
    public void deleteAttachment(Long id) throws IOException {
        Attachment attachment = attachmentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(ExceptionConstant.ATTACHMENT_NOT_FOUND + id));

        Path path = Paths.get(attachment.getAbsolutePath());
        if (Files.exists(path)) {
            Files.delete(path);
        }

        attachmentRepository.delete(attachment);
    }

    private void validateFile(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException(ExceptionConstant.FILE_EMPTY);
        }
        if (file.getSize() > MAX_FILE_SIZE) {
            throw new IllegalArgumentException(ExceptionConstant.FILE_SIZE_EXCEEDED);
        }

        String extension = getFileExtension(file.getOriginalFilename());
        boolean allowed = false;
        for (String ext : ALLOWED_TYPES) {
            if (ext.equalsIgnoreCase(extension)) {
                allowed = true;
                break;
            }
        }
        if (!allowed) {
            throw new IllegalArgumentException(ExceptionConstant.FILE_TYPE_NOT_ALLOWED);
        }
    }

    private String getFileExtension(String fileName) {
        if (fileName == null || !fileName.contains(".")) return "";
        return fileName.substring(fileName.lastIndexOf(".") + 1);
    }

    private AttachmentDTO mapToDTO(Attachment attachment) {
        return AttachmentDTO.builder()
                .id(attachment.getId())
                .docName(attachment.getDocName())
                .realFileName(attachment.getRealFileName())
                .docType(attachment.getDocType())
                .absolutePath(attachment.getAbsolutePath())
                .mimeType(attachment.getMimeType())
                .labelName(attachment.getLabelName())
                .portalVariableName(attachment.getPortalVariableName())
                .formPart(attachment.getFormPart())
                .fieldIdentifier(attachment.getFieldIdentifier())
                .uploadedBy(attachment.getUploadedBy())
                .uploadedAt(attachment.getUploadedAt())
                .build();
    }
}
