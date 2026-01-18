package edu.rutmiit.demo.demorest.listeners;

import edu.rutmiit.demo.events.AstronautRatedEvent;
import org.springframework.amqp.rabbit.annotation.*;
import org.springframework.stereotype.Component;

@Component
public class InternalAnalyticsListener {

    @RabbitListener(
            bindings = @QueueBinding(
                    value = @Queue(name = "q.cosmos.analytics.log", durable = "true"),
                    exchange = @Exchange(name = "cosmos-analytics-fanout", type = "fanout")
            )
    )
    public void logMissionRating(AstronautRatedEvent event) {
        System.out.println(
                "Mission " + event.missionId() +
                        " rated with score " + event.score()
        );
    }
}
