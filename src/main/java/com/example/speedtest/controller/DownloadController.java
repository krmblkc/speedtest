package com.example.speedtest.controller;

import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.speedtest.constants.RestAPI;

import java.io.IOException;
import java.util.Random;

@RestController
@RequestMapping("/test/")
public class DownloadController {

    @GetMapping(value = RestAPI.DOWNLOAD,produces = MediaType.APPLICATION_OCTET_STREAM_VALUE)
    public void download(HttpServletResponse response,
                         @RequestParam(name = "size",defaultValue = "5000000") long size) throws IOException {

        response.setHeader("Cache-Control","no-store,no-cache,must-revalidate");
        response.setHeader("Content-Disposition","attachment; filename=\"payload.bin\"");

        ServletOutputStream out = response.getOutputStream();
        byte[] buffer = new byte[64 * 1024];

        new Random().nextBytes(buffer);

        long remaining = size;

        while (remaining > 0) {
            int toWrite = (int) Math.min(buffer.length, remaining);

            out.write(buffer,0,toWrite);
            remaining -= toWrite;
            out.flush();
        }
        out.close();
    }

}
