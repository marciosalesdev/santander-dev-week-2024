package com.marciosalesdev.sdw24.application;

import com.marciosalesdev.sdw24.domain.exception.ChampionsNotFoundException;
import com.marciosalesdev.sdw24.domain.models.Champions;
import com.marciosalesdev.sdw24.domain.ports.ChampionsRepository;

public record AskChampionsUseCase(ChampionsRepository championsRepository) {


    public String askChampionsId(Long championId, String question) {

    Champions champion = championsRepository.findById(championId).orElseThrow(() ->
             new ChampionsNotFoundException(championId));
     String championsContexts = champion.genereteContextQuestion(question);
    return championsContexts;
    }
}


