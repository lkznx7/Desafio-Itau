package com.lkznx7.desafioitau.Dto;

import java.math.BigDecimal;

public record EstatisticaResponse(
    long count,
    BigDecimal sum,
    BigDecimal avg,
    BigDecimal min,
    BigDecimal max
) {
}
