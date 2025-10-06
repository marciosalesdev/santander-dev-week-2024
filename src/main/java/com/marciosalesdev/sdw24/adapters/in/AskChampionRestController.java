package com.marciosalesdev.sdw24.adapters.in;

import com.marciosalesdev.sdw24.application.AskChampionsUseCase;
import com.marciosalesdev.sdw24.application.ListChampionsUseCase;
import com.marciosalesdev.sdw24.domain.models.Champions;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/champions")
public record AskChampionRestController(AskChampionsUseCase useCase) {


    @PostMapping("/{championId}/ask")
    public AskChampionResponse askChampions(
            @PathVariable Long championId,
            @RequestBody AskChampionRequest request) {

    String answer = useCase.askChampionsId(championId,request.question());

        return new AskChampionResponse(answer);
     }

    public record AskChampionRequest(String question){}
    public record AskChampionResponse(String answer){}

}
