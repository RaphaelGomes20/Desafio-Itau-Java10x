package dev.java10x.itaujava10x.Transacoes;

import dev.java10x.itaujava10x.Estatisticas.EstatisticaDTO;
import org.springframework.stereotype.Repository;


import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

@Repository
public class TransacaoRepository {

    List<TransacaoRequest> listaDeTransacoes =new ArrayList<>();

    //Salvar os dados em um lista
    public void salvarDados(TransacaoRequest transacaoRequest){
        listaDeTransacoes.add(transacaoRequest);
    }
    //Apargar a lista depois de 60 segundos
    public void limparDados(TransacaoRequest transacaoRequest) {
    }
    //Apgar todas as transações da lista
    public void deletarDados() {
        listaDeTransacoes.clear();
    }

    // Gerar estatistica
    public EstatisticaDTO estatistica(OffsetDateTime horaAtual) {
        if (listaDeTransacoes.isEmpty()) {
            return new EstatisticaDTO(0L, 0.0,0.0,0.0,0.0);
        }

        //transformar a lista de transaçoes em numeros para fazer uma operaçao
        final var summary = listaDeTransacoes.stream().filter(t ->
                        t.getDataHora().isAfter(horaAtual) || t.getDataHora().isEqual(horaAtual)
                        )
                .mapToDouble(t ->t.getValor().doubleValue())
                .summaryStatistics();

        return new EstatisticaDTO(
                summary.getCount(),
                summary.getAverage(),
                summary.getMax(),
                summary.getMin(),
                summary.getSum());


    }

}
