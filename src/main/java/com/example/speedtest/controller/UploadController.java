package com.example.speedtest.controller;

import jakarta.servlet.ServletInputStream;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.speedtest.constants.RestAPI;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController()
public class UploadController {

    @PostMapping(value = RestAPI.UPLOAD, consumes = MediaType.APPLICATION_OCTET_STREAM_VALUE)
    public ResponseEntity<String> upload(HttpServletRequest request) throws IOException {
        ServletInputStream inputStream = request.getInputStream();

        byte[] buffer = new byte[64 * 1024];
        long total = 0;
        int len;
        while ((len = inputStream.read(buffer)) != -1) {
            total += len;
        }

        return ResponseEntity.ok("{\"receivedBytes\":" + total + "}");
    }
}
