package com.marciosalesdev.sdw24.application;

import com.marciosalesdev.sdw24.domain.models.Champions;
import com.marciosalesdev.sdw24.domain.ports.ChampionsRepository;

import java.util.List;

public record ListChampionsUseCase(ChampionsRepository championsRepository) {

    public List<Champions> findAll(){
        return championsRepository.findAll();
    }
}
