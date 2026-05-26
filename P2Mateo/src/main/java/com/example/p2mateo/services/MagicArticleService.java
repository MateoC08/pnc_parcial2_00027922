package com.example.p2mateo.services;

import com.example.p2mateo.domain.dto.reponse.magicarticle.MagicArticleResponse;
import com.example.p2mateo.domain.dto.request.CreateMagicArticleRequest;

public interface MagicArticleService {
    //Proveedores xd

    //Artefactos
    MagicArticleResponse createMagicArticle(CreateMagicArticleRequest request);
    MagicArticleResponse getMagicArticleById(Long id);
    MagicArticleResponse updateMagicArticlebyId(Long id, CreateMagicArticleRequest request);
    void deleteMagicArticleById(Long id);
}
