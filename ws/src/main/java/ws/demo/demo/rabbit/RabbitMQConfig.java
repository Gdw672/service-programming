package ws.demo.demo.rabbit;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.FanoutExchange;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;



@Configuration
public class RabbitMQConfig {

    public static final String COSMOS_ANALYTICS_FANOUT = "cosmos-analytics-fanout";
    @Bean
    public FanoutExchange analyticsExchange() {
        return new FanoutExchange(COSMOS_ANALYTICS_FANOUT, true, false);
    }

    @Bean
    public Queue notificationQueue() {
        return new Queue("q.notifications.browser", true); // durable
    }

    @Bean
    public Binding notificationBinding(FanoutExchange analyticsExchange, Queue notificationQueue) {
        return BindingBuilder.bind(notificationQueue).to(analyticsExchange);
    }

    // 4️⃣ Конвертер JSON
    @Bean
    public MessageConverter messageConverter() {
        return new Jackson2JsonMessageConverter();
    }
}

