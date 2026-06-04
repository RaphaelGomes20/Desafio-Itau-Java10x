package dev.java10x.itaujava10x.Estatisticas;

import lombok.Getter;

@Getter
public class EstatisticaDTO {

    private final Long count;
    private final Double avg;
    private final Double max;
    private final Double min;
    private final Double sum;

    public EstatisticaDTO(Long count, Double avg, Double max, Double min, Double sum) {
        this.count = count;
        this.avg = avg;
        this.max = max;
        this.min = min;
        this.sum = sum;
    }

}
