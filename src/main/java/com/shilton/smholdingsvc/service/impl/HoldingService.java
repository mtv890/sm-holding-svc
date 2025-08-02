package com.shilton.smholdingsvc.service.impl;

import com.shilton.smholdingsvc.domain.holding.Holding;
import com.shilton.smholdingsvc.exception.NotFoundException;
import com.shilton.smholdingsvc.repository.HoldingRepository;
import com.shilton.smholdingsvc.service.IHoldingService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class HoldingService implements IHoldingService {

    private final static Logger LOG = LoggerFactory.getLogger(HoldingService.class);

    private final HoldingRepository holdingRepository;

    public HoldingService(HoldingRepository holdingRepository) {
        this.holdingRepository = holdingRepository;
    }

    @Override
    @Transactional
    public Holding reserveHolding(String userId, String stockSymbol, BigDecimal quantity) {
        Holding holding = this.getHoldingByUserIdAndStock(userId, stockSymbol);
        holding.reserve(quantity);
        return holdingRepository.save(holding);
    }

    @Override
    @Transactional
    public Holding releaseHolding(String userId, String stockSymbol, BigDecimal quantity) {
        Holding holding = this.getHoldingByUserIdAndStock(userId, stockSymbol);
        holding.release(quantity);
        return holdingRepository.save(holding);
    }

    @Override
    @Transactional
    public Holding transferOutHolding(String userId, String stockSymbol, BigDecimal quantity) {
        Holding holding = getHoldingByUserIdAndStock(userId, stockSymbol);
        holding.debit(quantity);
        return holdingRepository.save(holding);
    }

    @Override
    @Transactional
    public Holding transferInHolding(String userId, String stockSymbol, BigDecimal quantity) {
        Holding holding = holdingRepository.findByUserIdAndSymbol(userId, stockSymbol).orElse(new Holding());
        holding.credit(quantity);
        return holdingRepository.save(holding);
    }

    private Holding getHoldingByUserIdAndStock(String userId, String stockSymbol) {
        return holdingRepository.findByUserIdAndSymbol(userId, stockSymbol).orElseThrow(() -> {
            LOG.error("User {} doesnt have {}", userId, stockSymbol);
            return new NotFoundException("UserId+Symbol not found");
        });
    }

    @Override
    public List<Holding> getHoldingsByUserId(String userId) {
        List<Holding> holdings = holdingRepository.findHoldingsByUserId(userId);
        if (holdings.isEmpty()) {
            LOG.error("No holdings found for user {}", userId);
            throw new NotFoundException("No holdings found for user");
        }
        return holdings;
    }

}
