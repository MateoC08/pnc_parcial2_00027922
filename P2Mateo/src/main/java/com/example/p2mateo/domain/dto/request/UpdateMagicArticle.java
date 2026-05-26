package com.example.p2mateo.domain.dto.request;

import com.example.p2mateo.common.enums.Type;
import com.example.p2mateo.domain.entities.MagicProvider;
import jakarta.validation.constraints.DecimalMin;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class UpdateMagicArticle {
    private String name;
    private Type type;
    @DecimalMin(value = "0", message = "El precio debe ser mayor a 0")
    private BigDecimal price;
    private MagicProvider magicProvider;
}
