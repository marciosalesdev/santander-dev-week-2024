package com.marciosalesdev.sdw24.domain.exception;

public class ChampionsNotFoundException extends RuntimeException {
    public ChampionsNotFoundException(Long championId) {
        super("Champion %d found with id ".formatted(championId));
    }
}
