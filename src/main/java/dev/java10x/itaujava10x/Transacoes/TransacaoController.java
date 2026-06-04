package dev.java10x.itaujava10x.Transacoes;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jdk.jfr.Description;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/transacao")
@Tag(name = "Transações",
description = "Endpoints repossaveis por criar e adicionar as transações em uma lista ")
public class TransacaoController {

    @Autowired
    private TransacaoService transacaoservice;

    @Autowired
    private TransacaoRepository transacaoRepository;

    @PostMapping
    @Operation(summary = "Cria Transação",
    description = "recebe uma transação valida e adiciona em uma lista"
    )
    @ApiResponse(
            responseCode = "201",
            description = "Transação criada com sucesso"
    )
    @ApiResponse(
            responseCode = "422",
            description = "Erro de validação capturado"
    )
    @ApiResponse(
            responseCode = "400",
            description = "Erro inesperado no servidor"
    )

    public ResponseEntity adicionar(@RequestBody TransacaoRequest transacaoRequest) {
        log.info("enviada requisição de transação para o servidor: ");

        try {
            transacaoservice.validartransacao(transacaoRequest);
            transacaoRepository.salvarDados(transacaoRequest);
            return ResponseEntity.status(HttpStatus.CREATED).build();

        } catch (IllegalArgumentException exception) {
            log.error("Erro em uma ou mais validações, tente novamente");
            return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).build();

        }catch (Exception e) {
            log.error("erro no servidor, tente novamente: ");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }

    }
    @DeleteMapping
    public ResponseEntity deletar(){
        transacaoRepository.deletarDados();
        return ResponseEntity.status(HttpStatus.OK).build();

    }

}
