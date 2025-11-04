package com.example.controller;

import com.example.service.UrlShortenerService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;

@RestController
@AllArgsConstructor
public class UrlShortenerController {

    private final UrlShortenerService urlShortenerService;

    @PostMapping("/api/url/generate-short-url")
    public ResponseEntity<String> generateShortUrl(@RequestBody String originalString) {
        String shortCode = urlShortenerService.generateShortUrl(originalString);
        String shortUrl = "http://localhost:8080/" + shortCode;
        return ResponseEntity.ok(shortUrl);
    }

    @GetMapping("/{shortCode}")
    public RedirectView redirectToUrl(@PathVariable String shortCode) {
        String originalUrl = urlShortenerService.getOriginalUrl(shortCode);
        if (originalUrl == null) {
            throw new RuntimeException("URL not found");
        }
        return new RedirectView(originalUrl);
    }

    @GetMapping("/api/url/{shortCode}")
    public ResponseEntity<String> getOriginalUrl(@PathVariable String shortCode) {
        String originalUrl = urlShortenerService.getOriginalUrl(shortCode);
        if (originalUrl == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(originalUrl);
    }
}
