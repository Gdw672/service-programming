package edu.rutmiit.demo.audit_service.listeners;

import edu.rutmiit.demo.events.AstronautRatedEvent;
import edu.rutmiit.demo.events.MissionCreatedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class CosmosEventListener {

    private static final Logger log = LoggerFactory.getLogger(CosmosEventListener.class);

    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(name = "mission-notification-queue", durable = "true"),
            exchange = @Exchange(name = RabbitMQConfig.COSMOS_EXCHANGE, type = "topic"),
            key = RabbitMQConfig.ROUTING_KEY_MISSION_CREATED
    ))
    public void handleMissionCreatedEvent(MissionCreatedEvent event) {
        log.info("Received new mission event: {}.", event);
    }

    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(name = "q.audit.analytics", durable = "true"),
            exchange = @Exchange(name = RabbitMQConfig.COSMOS_ANALYTICS_FANOUT, type = "fanout")
    ))
    public void handleAstronautRatedEvent(AstronautRatedEvent event) {
        log.info(
                "NOTIFY: Sending notification. Astronaut {} in mission {} has new rating: {} ({})",
                event.astronautId(),
                event.missionId(),
                event.score(),
                event.verdict()
        );
    }

}
