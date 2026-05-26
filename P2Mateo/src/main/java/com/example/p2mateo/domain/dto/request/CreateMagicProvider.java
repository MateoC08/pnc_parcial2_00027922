package com.example.p2mateo.domain.dto.request;

import com.example.p2mateo.common.enums.Type;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CreateMagicProvider {
    private String name;
    private Type type;
}
