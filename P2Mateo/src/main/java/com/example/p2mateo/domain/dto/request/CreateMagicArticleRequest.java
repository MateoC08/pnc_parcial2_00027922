package com.example.p2mateo.domain.dto.request;

import com.example.p2mateo.common.enums.Type;
import com.example.p2mateo.domain.entities.MagicArticle;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class CreateMagicArticleRequest {
    private String name;
    private Type type;
    @DecimalMin(value = "0.01", message = "El precio debe ser mayor a 0")
    private BigDecimal price;
    private MagicArticle provider;
}
