package com.example.p2mateo.domain.entities;

import com.example.p2mateo.common.enums.Type;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import lombok.*;
import org.hibernate.validator.internal.constraintvalidators.bv.number.bound.decimal.DecimalMaxValidatorForFloat;

import java.math.BigDecimal;

@Entity
@Table(name = "artefacts")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MagicArticle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String name;

    @Enumerated(EnumType.STRING)
    private Type type;

    private BigDecimal price;

    @Enumerated(EnumType.STRING)
    private MagicProvider provider;
}
