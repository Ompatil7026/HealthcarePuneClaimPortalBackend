package com.example.healthcareclaimportal.Logs;

import com.example.healthcareclaimportal.constant.LogConstant;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

@Tag(name = "Logs", description = "APIs to view and download server logs")
@RestController
public class LogController {

    @Value("${logging.file.name}")
    private String logFilePath;

    // -------------------- VIEW LOGS --------------------
    @GetMapping({"/api/logs", LogConstant.BASE_URL})
    public String getLogs() throws IOException {
        Path path = Path.of(logFilePath);

        if (!Files.exists(path)) {
            return LogConstant.LOG_NOT_FOUND;
        }

        List<String> allLines = Files.readAllLines(path);
        int total = allLines.size();
        int start = Math.max(0, total - 200);

        String logs = String.join("\n", allLines.subList(start, total));

        return "<pre>" + logs + "</pre>";
    }

    // -------------------- DOWNLOAD LOGS --------------------
    @GetMapping({"/api/logs/download", LogConstant.DOWNLOAD_LOGS})
    public ResponseEntity<Resource> downloadLogs() throws IOException {
        Path path = Path.of(logFilePath);

        if (!Files.exists(path)) {
            return ResponseEntity.notFound().build();
        }

        Resource resource = new FileSystemResource(path);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=app.log")
                .contentType(MediaType.TEXT_PLAIN)
                .body(resource);
    }
}
