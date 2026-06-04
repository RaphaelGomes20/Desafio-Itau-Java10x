package dev.java10x.itaujava10x.Estatisticas;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;

@Validated
@Component
@ConfigurationProperties(prefix = "estatistica")
public record EstatisticaProperties(
        // nao pode ser 0 ou numero negativo e tambem nao pode ser vazio
        @NotNull
        @Positive
        Integer segundos) {



}
