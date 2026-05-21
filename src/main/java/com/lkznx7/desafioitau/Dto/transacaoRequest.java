package com.lkznx7.desafioitau.Dto;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

public record TransacaoRequest(BigDecimal valor, OffsetDateTime dataHora) {
}
