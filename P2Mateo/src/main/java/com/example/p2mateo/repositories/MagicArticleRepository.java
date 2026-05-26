package com.example.p2mateo.repositories;

import com.example.p2mateo.domain.entities.MagicArticle;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface MagicArticleRepository extends CrudRepository<MagicArticle, Long> {
    boolean existsByNameIgnoreCase(String name);
}
