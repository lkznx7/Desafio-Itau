package com.lkznx7.desafioitau.repository;

import com.lkznx7.desafioitau.domain.Transacao;

import java.util.List;

public interface RepositoryService {

    void save(Transacao transacao);
    List<Transacao> findAll();
    void ClearAll();
}
