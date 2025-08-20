package com.alura.literalura.service;


import com.alura.literalura.dto.GutendexResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;


import java.net.URI;
import java.nio.charset.StandardCharsets;


@Component
public class GutendexClient {
private static final Logger log = LoggerFactory.getLogger(GutendexClient.class);
private static final String BASE = "https://gutendex.com/books/";


private final RestTemplate restTemplate = new RestTemplate();


public GutendexResponse search(String query) {
URI uri = UriComponentsBuilder.fromHttpUrl(BASE)
.queryParam("search", query)
.encode(StandardCharsets.UTF_8)
.build().toUri();


log.debug("GET {}", uri);
ResponseEntity<GutendexResponse> resp = restTemplate.getForEntity(uri, GutendexResponse.class);
return resp.getBody();
}
}