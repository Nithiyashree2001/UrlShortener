package com.example.service;

import com.example.model.UrlMapping;
import com.example.repository.UrlShortenerRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@AllArgsConstructor
public class UrlShortenerService {

    private final UrlShortenerRepository urlShortenerRepository;

    public String generateShortUrl(String originalUrl) {

        String processedUrl = originalUrl.trim();
//        if (!processedUrl.startsWith("http://") && !processedUrl.startsWith("https://")) {
//            processedUrl = "http://" + processedUrl;
//        }

        String code = UUID.randomUUID().toString().substring(0,6);

        UrlMapping urlMapping = new UrlMapping();
        urlMapping.setOriginalUrl(processedUrl);
        urlMapping.setShortUrl(code);

        urlShortenerRepository.save(urlMapping);
        return code;
    }

    public String getOriginalUrl(String shortUrl) {
        if (shortUrl == null || shortUrl.trim().isEmpty()) {
            return null;
        }
        UrlMapping urlMapping = urlShortenerRepository.findByShortUrl(shortUrl);
        return (urlMapping != null) ? urlMapping.getOriginalUrl() : null;
    }

}
