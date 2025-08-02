package com.shilton.smholdingsvc.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.config.RetryInterceptorBuilder;
import org.springframework.amqp.rabbit.config.SimpleRabbitListenerContainerFactory;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.retry.RejectAndDontRequeueRecoverer;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    public static final String TRANSFER_IN_QUEUE_NAME = "holding-in-queue";
    public static final String TRANSFER_IN_ROUTING_KEY = "holding-in-routing-key";

    public static final String TRANSFER_OUT_QUEUE_NAME = "holding-out-queue";
    public static final String TRANSFER_OUT_ROUTING_KEY = "holding-out-routing-key";

    public static final String EXCHANGE = "account-exchange";

    @Bean
    Queue holdingInQueue() {
        return new Queue(TRANSFER_IN_QUEUE_NAME, true);
    }

    @Bean
    Queue holdingOutQueue() {
        return new Queue(TRANSFER_OUT_QUEUE_NAME, true);
    }

    @Bean
    DirectExchange exchange() {
        return new DirectExchange(EXCHANGE);
    }

    @Bean
    Binding holdingInBinding(@Qualifier("holdingInQueue") Queue holdingInQueue,
                             DirectExchange exchange) {
        return BindingBuilder
                .bind(holdingInQueue)
                .to(exchange)
                .with(TRANSFER_IN_ROUTING_KEY);
    }

    @Bean
    Binding holdingOutBinding(@Qualifier("holdingOutQueue") Queue holdingOutQueue,
                              DirectExchange exchange) {
        return BindingBuilder
                .bind(holdingOutQueue)
                .to(exchange)
                .with(TRANSFER_OUT_ROUTING_KEY);
    }

    @Bean
    public SimpleRabbitListenerContainerFactory rabbitListenerContainerFactory(ConnectionFactory connectionFactory) {
        SimpleRabbitListenerContainerFactory factory = new SimpleRabbitListenerContainerFactory();
        factory.setConnectionFactory(connectionFactory);

        factory.setDefaultRequeueRejected(false);
        factory.setAdviceChain(
                RetryInterceptorBuilder.stateless()
                        .maxAttempts(3)
                        .backOffOptions(1000, 2.0, 10000)
                        .recoverer(new RejectAndDontRequeueRecoverer())
                        .build()
        );
        return factory;
    }
}
