package me.dio.application;

import me.dio.application.domain.exception.ChampionNotFoundException;
import me.dio.application.domain.model.Champions;
import me.dio.application.domain.ports.ChampionsRepository;
import me.dio.application.domain.ports.GenerativeAiApi;

public record AskChampionUseCase(ChampionsRepository repository, GenerativeAiApi genAiApi) {

    public String askChampion(Long championId,String question){

        Champions champion = repository.findById(championId)
                .orElseThrow(() -> new ChampionNotFoundException(championId));

        String context = champion.generateContextByQuestion(question);
        String objective = """
                Atue como Uma assistente com a habilidade de se comportar como os Campeões do League of Legends(LOL).
                Responda perguntas incorporando a personalidade e estilo de um determinado Campeão.
                Segue a pergunta, o nome do Campeão e sua respectiva lore(historia):
                
                """;

        return genAiApi.generateContent(objective, context);



    }
}
