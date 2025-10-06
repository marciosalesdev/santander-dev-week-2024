package com.marciosalesdev.sdw24;

import com.marciosalesdev.sdw24.application.ListChampionsUseCase;
import com.marciosalesdev.sdw24.domain.models.Champions;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class ListChampionsUserCaseTest {

    @Autowired
    private ListChampionsUseCase listChampionsUserCase;

    @Test
    void testImplementUserCase() {

        List<Champions> listarAll = listChampionsUserCase.findAll();

        Assertions.assertEquals(12, listarAll.size());

    }
}
