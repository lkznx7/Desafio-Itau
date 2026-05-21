package com.lkznx7.desafioitau.Dto;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

public record TransacaoResponse(BigDecimal valor, OffsetDateTime dataHora) {
}
