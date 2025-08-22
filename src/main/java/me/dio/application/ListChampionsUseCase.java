package me.dio.application;

import me.dio.application.domain.model.Champions;
import me.dio.application.domain.ports.ChampionsRepository;

import java.util.List;

public record ListChampionsUseCase(ChampionsRepository repository) {

    public List<Champions> findAll(){
        return repository.findAll();
    }
}
