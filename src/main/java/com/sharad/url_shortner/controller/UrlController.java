package com.sharad.url_shortner.controller;

import com.sharad.url_shortner.dto.ShortenRequest;
import com.sharad.url_shortner.service.UrlShortnerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.URISyntaxException;

@RestController
@RequiredArgsConstructor
public class UrlController {

    private final UrlShortnerService urlShortnerService;

    @PostMapping("/shorten")
    public ResponseEntity<String> shortenUrl(@RequestBody @Valid ShortenRequest request){
        String shortUrl = urlShortnerService.shortenUrl(request.longUrl());
        return ResponseEntity.ok("http://localhost:8080/"+shortUrl);
    }

    @GetMapping("/{shortUrl}")
    public ResponseEntity<Void> getOriginalUrl(@PathVariable @Valid String shortUrl) throws URISyntaxException {
        String originalUrl = urlShortnerService.getOriginalUrl(shortUrl);
        if(originalUrl == null){
            return ResponseEntity.notFound().build();
        }
        URI newuri = new URI(originalUrl);
        HttpHeaders headers = new HttpHeaders();
        headers.setLocation(newuri);
        return new ResponseEntity(headers,HttpStatus.TEMPORARY_REDIRECT);
    }
}
