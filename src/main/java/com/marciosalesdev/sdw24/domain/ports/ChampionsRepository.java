package com.marciosalesdev.sdw24.domain.ports;

import com.marciosalesdev.sdw24.domain.models.Champions;

import java.util.List;
import java.util.Optional;

public interface ChampionsRepository {

    List<Champions> findAll();

    Optional<Champions> findById(Long id);
}
