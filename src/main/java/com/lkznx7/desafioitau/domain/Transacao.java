package com.lkznx7.desafioitau.domain;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

public class Transacao {
    BigDecimal valor;
    OffsetDateTime dataHora;
    public Transacao(BigDecimal valor, OffsetDateTime dataHora) {
        this.valor = valor;
        this.dataHora = dataHora;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public OffsetDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(OffsetDateTime dataHora) {
        this.dataHora = dataHora;
    }
}
