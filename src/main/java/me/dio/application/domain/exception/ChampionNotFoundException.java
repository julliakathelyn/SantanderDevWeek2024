package me.dio.application.domain.exception;

public class ChampionNotFoundException extends RuntimeException {
    public ChampionNotFoundException(Long championId) {
        //super(STR."""Champion \{championId} not found.""");
        super("Champion %d not found.".formatted(championId));
    }
}
