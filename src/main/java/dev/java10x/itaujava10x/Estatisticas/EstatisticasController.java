package dev.java10x.itaujava10x.Estatisticas;

import dev.java10x.itaujava10x.Transacoes.TransacaoRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.OffsetDateTime;

@Slf4j
@RestController
@RequestMapping("/estatistica")
public class EstatisticasController {


    private EstatisticaProperties estatisticaProperties;

    @Autowired
    private TransacaoRepository transacaoRepository;

    //criar uma rota de estatisticas e uma lógica para trabalhar com os dados

    @GetMapping
    public ResponseEntity estatistica() {
        // log de requisição criado via lombok
          log.info("Calculando estatísticas de transsações");

        // calcular quantas transaçoes acontecem em N segundos
        final var horaAtual = OffsetDateTime
                .now()
                .minusSeconds(estatisticaProperties.segundos());
                return ResponseEntity.ok(transacaoRepository.estatistica(horaAtual));

    }

}
