package com.example.repository;

import com.example.model.UrlMapping;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UrlShortenerRepository extends JpaRepository<UrlMapping,Integer> {
    UrlMapping findByShortUrl(String originalUrl);
}
