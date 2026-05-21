package com.lkznx7.desafioitau.mapper;

import com.lkznx7.desafioitau.Dto.TransacaoRequest;
import com.lkznx7.desafioitau.Dto.TransacaoResponse;
import com.lkznx7.desafioitau.domain.Transacao;

public interface Mapper {

    Transacao DtoToTransacao (TransacaoRequest transacaoRequest);
    TransacaoResponse TransacaoToDto (Transacao transacao);



}
