package com.lkznx7.desafioitau.mapper;

import com.lkznx7.desafioitau.Dto.TransacaoRequest;
import com.lkznx7.desafioitau.Dto.TransacaoResponse;
import com.lkznx7.desafioitau.domain.Transacao;
import org.springframework.stereotype.Component;

@Component
public class TransacaoMapper implements Mapper {

    @Override
    public Transacao DtoToTransacao(TransacaoRequest transacaoRequest) {
        return new Transacao(transacaoRequest.valor(), transacaoRequest.dataHora());
    }

    @Override
    public TransacaoResponse TransacaoToDto(Transacao transacao) {
        return new TransacaoResponse(transacao.getValor(), transacao.getDataHora());
    }
}
