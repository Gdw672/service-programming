package ws.demo.demo;

import edu.rutmiit.demo.events.MissionRatedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import ws.demo.demo.handler.NotificationHandler;

@Component
public class NotificationListener {

    private static final Logger log = LoggerFactory.getLogger(NotificationListener.class);
    private final NotificationHandler notificationHandler;

    public NotificationListener(NotificationHandler notificationHandler) {
        this.notificationHandler = notificationHandler;
    }

    @RabbitListener(
            bindings = @QueueBinding(
                    value = @Queue(name = "q.notifications.browser", durable = "true"),
                    exchange = @Exchange(name = "cosmos-analytics-fanout", type = "fanout")
            )
    )
    public void handleMissionRatedEvent(MissionRatedEvent event) {
        log.info("Received event from RabbitMQ: {}", event);

        String userMessage = String.format(
                "{\"type\": \"RATING_UPDATE\", \"missionId\": %d, \"score\": %d, \"conclusion\": \"%s\"}",
                event.missionId(), event.score(), event.conclusion()
        );

        notificationHandler.broadcast(userMessage);
    }
}
