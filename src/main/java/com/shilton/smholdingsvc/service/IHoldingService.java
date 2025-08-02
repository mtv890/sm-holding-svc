package com.shilton.smholdingsvc.service;


import com.shilton.smholdingsvc.domain.holding.Holding;

import java.math.BigDecimal;
import java.util.List;

public interface IHoldingService {

    Holding reserveHolding(String userId, String stockSymbol, BigDecimal quantity);

    Holding releaseHolding(String userId, String stockSymbol, BigDecimal quantity);

    Holding transferOutHolding(String userId, String stockSymbol, BigDecimal quantity);

    Holding transferInHolding(String userId, String stockSymbol, BigDecimal quantity);

    List<Holding> getHoldingsByUserId(String userId);
}
