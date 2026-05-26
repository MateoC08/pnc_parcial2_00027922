package com.example.p2mateo.common.mappers;

import com.example.p2mateo.domain.dto.reponse.magicarticle.MagicArticleResponse;
import com.example.p2mateo.domain.dto.request.CreateMagicArticleRequest;
import com.example.p2mateo.domain.entities.MagicArticle;
import org.springframework.stereotype.Component;

@Component
public class MagicArticleMapper {
    public MagicArticle toEntity(CreateMagicArticleRequest request){
        return MagicArticle.builder()
                .name(request.getName())
                .type(request.getType())
                .price(request.getPrice())
                .provider(request.getProvider().getProvider())
                .build();
    }

    public MagicArticleResponse toEntity(MagicArticle article){
        return MagicArticleResponse.builder()
                .id(article.getId())
                .name(article.getName())
                .type(article.getType())
                .price(article.getPrice())
                .provider(article.getProvider())
                .build();
    }
}
