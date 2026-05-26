package com.example.p2mateo.domain.dto.reponse.magicarticle;

import com.example.p2mateo.common.enums.Type;
import com.example.p2mateo.domain.entities.MagicProvider;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
@Getter
@Setter
@Builder
public class MagicArticleResponse {
    private Long id;
    private String name;
    private Type type;
    private BigDecimal price;
    private MagicProvider provider;
}
