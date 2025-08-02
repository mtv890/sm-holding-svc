package com.shilton.smholdingsvc.messaging;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.shilton.smholdingsvc.config.RabbitConfig;
import com.shilton.smholdingsvc.controller.dto.HoldingRequest;
import com.shilton.smholdingsvc.exception.NotFoundException;

import com.shilton.smholdingsvc.service.IHoldingService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class HoldingListener {

    private static final Logger LOG = LoggerFactory.getLogger(HoldingListener.class);

    private final ObjectMapper objectMapper;
    private final IHoldingService holdingService;

    public HoldingListener(ObjectMapper objectMapper, IHoldingService holdingService) {
        this.objectMapper = objectMapper;
        this.holdingService = holdingService;
    }

    @RabbitListener(queues = RabbitConfig.TRANSFER_IN_QUEUE_NAME)
    public void processTransferIn(String payload) {
        LOG.info("Got from queue [{}]: {}", RabbitConfig.TRANSFER_IN_QUEUE_NAME, payload);
        try {
            HoldingRequest holding = objectMapper.readValue(payload, HoldingRequest.class);
            holdingService.transferInHolding(holding.userId(), holding.stockSymbol(), holding.quantity());
        } catch (JsonProcessingException | NotFoundException e) {
            LOG.error("Error processing HoldingRequest", e);
        }
    }

    @RabbitListener(queues = RabbitConfig.TRANSFER_OUT_QUEUE_NAME)
    public void processTransferOut(String payload) {
        LOG.info("Got from queue [{}]: {}", RabbitConfig.TRANSFER_OUT_QUEUE_NAME, payload);
        try {
            HoldingRequest holding = objectMapper.readValue(payload, HoldingRequest.class);
            holdingService.transferOutHolding(holding.userId(), holding.stockSymbol(), holding.quantity());
        } catch (JsonProcessingException | NotFoundException e) {
            LOG.error("Error processing HoldingRequest", e);
        }
    }
}
