package com.example.p2mateo.controllers;

import com.example.p2mateo.domain.dto.reponse.magicarticle.MagicArticleResponse;
import com.example.p2mateo.domain.dto.request.CreateMagicArticleRequest;
import com.example.p2mateo.services.MagicArticleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/artefacts")
@RequiredArgsConstructor
public class MagicArticleController {
    private final MagicArticleService magicArticleService;

    @PostMapping
    public ResponseEntity<MagicArticleResponse> createMagicArticle(
            @Valid @RequestBody CreateMagicArticleRequest request)
    {
        MagicArticleResponse response =  magicArticleService.createMagicArticle(request);
        return ResponseEntity .status(HttpStatus.CREATED).body(response);
    }
}
