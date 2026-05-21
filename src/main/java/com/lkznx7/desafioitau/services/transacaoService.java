package com.lkznx7.desafioitau.services;

import com.lkznx7.desafioitau.Dto.EstatisticaResponse;
import com.lkznx7.desafioitau.Dto.TransacaoRequest;
import com.lkznx7.desafioitau.Dto.TransacaoResponse;
import com.lkznx7.desafioitau.domain.Transacao;
import com.lkznx7.desafioitau.mapper.Mapper;
import com.lkznx7.desafioitau.repository.RepositoryService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.OffsetDateTime;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Optional;

@Service
public class TransacaoService {

    private final RepositoryService repositoryService;
    private final Mapper mapper;

    public TransacaoService(RepositoryService repositoryService, Mapper mapper) {
        this.repositoryService = repositoryService;
        this.mapper = mapper;
    }

    public Optional<TransacaoResponse> criarTransacao(TransacaoRequest request) {
        if (request == null || request.valor() == null || request.dataHora() == null) {
            return Optional.empty();
        }

        OffsetDateTime agora = OffsetDateTime.now();
        
        // Validações: valor não negativo e data não futura
        if (request.valor().compareTo(BigDecimal.ZERO) >= 0 && 
            !request.dataHora().isAfter(agora)) {
            
            Transacao transacao = mapper.DtoToTransacao(request);
            repositoryService.save(transacao);
            return Optional.of(mapper.TransacaoToDto(transacao));
        }

        return Optional.empty();
    }

    public void limparTodas() {
        repositoryService.ClearAll();
    }

    public EstatisticaResponse calcularEstatisticas() {
        OffsetDateTime limite = OffsetDateTime.now().minusSeconds(60);
        List<Transacao> transacoes = repositoryService.findAll();

        long count = 0;
        BigDecimal sum = BigDecimal.ZERO;
        BigDecimal min = null;
        BigDecimal max = null;

        for (Transacao t : transacoes) {
            if (!t.getDataHora().isBefore(limite)) {
                BigDecimal valor = t.getValor();
                sum = sum.add(valor);
                count++;

                if (min == null || valor.compareTo(min) < 0) {
                    min = valor;
                }
                if (max == null || valor.compareTo(max) > 0) {
                    max = valor;
                }
            }
        }

        if (count == 0) {
            return new EstatisticaResponse(0, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO);
        }

        BigDecimal avg = sum.divide(BigDecimal.valueOf(count), 2, RoundingMode.HALF_UP);

        return new EstatisticaResponse(
                count,
                sum.setScale(2, RoundingMode.HALF_UP),
                avg,
                min.setScale(2, RoundingMode.HALF_UP),
                max.setScale(2, RoundingMode.HALF_UP)
        );
    }
}
