package edu.rutmiit.demo.demorest.config;

import org.springframework.amqp.core.FanoutExchange;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String COSMOS_EXCHANGE = "cosmos-exchange";

    public static final String ROUTING_KEY_MISSION_CREATED = "mission.created";
    public static final String ROUTING_KEY_ASTRONAUT_CREATED = "astronaut.created";

    public static final String COSMOS_ANALYTICS_FANOUT = "cosmos-analytics-fanout";

    @Bean
    public TopicExchange cosmosExchange() {
        return new TopicExchange(COSMOS_EXCHANGE, true, false);
    }

    @Bean
    public FanoutExchange analyticsExchange() {
        return new FanoutExchange(COSMOS_ANALYTICS_FANOUT, true, false);
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }
}


