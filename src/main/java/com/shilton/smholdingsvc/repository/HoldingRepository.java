package com.shilton.smholdingsvc.repository;

import com.shilton.smholdingsvc.domain.holding.Holding;
import com.shilton.smholdingsvc.domain.holding.HoldingId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface HoldingRepository extends JpaRepository<Holding, HoldingId> {
    Optional<Holding> findByUserIdAndSymbol(String userId, String stockSymbol);
    List<Holding> findHoldingsByUserId(String userId);
}
