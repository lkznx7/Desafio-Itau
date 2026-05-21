package com.lkznx7.desafioitau.repository;

import com.lkznx7.desafioitau.domain.Transacao;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Repository
public class TransacaoRepository implements RepositoryService {

    CopyOnWriteArrayList<Transacao> transacoes = new CopyOnWriteArrayList<>();

    @Override
    public void save(Transacao transacao) {
        transacoes.add(transacao);
    }

    @Override
    public List<Transacao> findAll() {
        return List.copyOf(transacoes);
    }

    @Override
    public void ClearAll() {
        transacoes.clear();
    }
}
