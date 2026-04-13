package com.sharad.url_shortner.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UrlShortnerService {

    private final HashMap<String, String> urlMap = new HashMap<>();

    public String shortenUrl(String url){
        String alias = UUID.randomUUID().toString().substring(0,10);
        urlMap.put(alias,url);
        return alias;
    }

    public String getOriginalUrl(String alias){
        return urlMap.get(alias);
    }
}
