package com.example.p2mateo.services.impl;

import com.example.p2mateo.domain.dto.reponse.magicarticle.MagicArticleResponse;
import com.example.p2mateo.domain.dto.request.CreateMagicArticleRequest;
import com.example.p2mateo.exceptions.BadRequestException;
import com.example.p2mateo.repositories.MagicArticleRepository;
import com.example.p2mateo.services.MagicArticleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MagicArticleImpl implements MagicArticleService {
    private final MagicArticleRepository repository;
    private final MagicArticleService magicArticleMapper;

    @Override
    public MagicArticleResponse createMagicArticle(CreateMagicArticleRequest request) {
        validateUniqueName
    }

    private void validateUniqueName(CreateMagicArticleRequest request) {
        if (MagicArticleRepository.existsByNameIgnoreCase(name)){
            throw new BadRequestException("ya existe bro")
        }
    }

}
