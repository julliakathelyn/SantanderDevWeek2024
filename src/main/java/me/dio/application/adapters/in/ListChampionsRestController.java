package me.dio.application.adapters.in;

import io.swagger.v3.oas.annotations.tags.Tag;
import me.dio.application.ListChampionsUseCase;
import me.dio.application.domain.model.Champions;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Tag(name ="Campeões", description = "Endpoints do dominio de Campeões do LOL.")
@RestController
@RequestMapping("/champions")
public record ListChampionsRestController(ListChampionsUseCase useCase ) {

    @GetMapping
    public List<Champions> findAllChampions(){
        return useCase.findAll();
    }

}
