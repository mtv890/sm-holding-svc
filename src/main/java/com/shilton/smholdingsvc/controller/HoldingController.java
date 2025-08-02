package com.shilton.smholdingsvc.controller;

import com.shilton.smholdingsvc.controller.dto.HoldingRequest;
import com.shilton.smholdingsvc.domain.holding.Holding;
import com.shilton.smholdingsvc.service.IHoldingService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/holding")
public class HoldingController {

    private final IHoldingService holdingService;

    public HoldingController(IHoldingService holdingService) {
        this.holdingService = holdingService;
    }


    @ResponseBody
    @ResponseStatus(HttpStatus.OK)
    @PostMapping(value = "reserve")
    @Operation(summary = "Reserve an stock quantity  for a user")
    public Holding reserveHolding(@RequestBody HoldingRequest request) {
        return holdingService.reserveHolding(request.userId(), request.stockSymbol(), request.quantity());
    }

    @ResponseBody
    @ResponseStatus(HttpStatus.OK)
    @PostMapping(value = "release")
    @Operation(summary = "Release an stock quantity  for a user")
    public Holding releaseHolding(@RequestBody HoldingRequest request) {
        return holdingService.releaseHolding(request.userId(), request.stockSymbol(), request.quantity());
    }

    @ResponseBody
    @ResponseStatus(HttpStatus.OK)
    @PostMapping(value = "transfer-in")
    @Operation(summary = "Transfer in an stock quantity for a user")
    public Holding transferInHolding(@RequestBody HoldingRequest request) {
        return holdingService.transferInHolding(request.userId(), request.stockSymbol(), request.quantity());
    }

    @ResponseBody
    @ResponseStatus(HttpStatus.OK)
    @PostMapping(value = "transfer-out")
    @Operation(summary = "Transfer out an stock quantity  for a user")
    public Holding transferOutHolding(@RequestBody HoldingRequest request) {
        return holdingService.transferOutHolding(request.userId(), request.stockSymbol(), request.quantity());
    }
}
