package com.marciosalesdev.sdw24.adapters.in;

import com.marciosalesdev.sdw24.application.ListChampionsUseCase;
import com.marciosalesdev.sdw24.domain.models.Champions;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/champions")
public record ListChampionsRestController (ListChampionsUseCase useCase) {


    @GetMapping
    public List<Champions> championsList() {
        return useCase.findAll();
    }
}
