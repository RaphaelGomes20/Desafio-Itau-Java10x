package dev.java10x.itaujava10x.Transacoes;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Service
public class TransacaoService {

    public void validartransacao(TransacaoRequest transacaoRequest){

        //transação maior ou igual a 0
        if (transacaoRequest.getValor().compareTo(BigDecimal.ZERO) < 0 ) {
            //transação não é valida valor menor ou igual a zero
        throw new IllegalArgumentException("Erro: Essa transação não é válida");
        }

        //data menor ou igual a data de hoje
        if (transacaoRequest.getDataHora().isAfter(OffsetDateTime.now())) {
            throw new IllegalArgumentException("Erro: Essa data não é válida");
        }

        // data presente (body não pode ser vazio)


        //Hora presente


    }

}
