package com.example.p2mateo.domain.dto.reponse.magicprovider;

import com.example.p2mateo.common.enums.Type;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class MagicProviderResponse {
    private Long id;
    private String name;
    private Type type;
}
