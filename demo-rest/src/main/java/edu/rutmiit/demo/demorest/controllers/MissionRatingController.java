package edu.rutmiit.demo.demorest.controllers;

import edu.rutmiit.demo.demorest.config.RabbitMQConfig;
import edu.rutmiit.demo.events.MissionRatedEvent;
import grpc.demo.AnalyticsServiceGrpc;
import grpc.demo.MissionRatingRequest;
import io.micrometer.observation.annotation.Observed;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Observed(name = "missionrating.controller")
public class MissionRatingController {

    @GrpcClient("analytics-service")
    private AnalyticsServiceGrpc.AnalyticsServiceBlockingStub analyticsStub;

    private final RabbitTemplate rabbitTemplate;

    public MissionRatingController(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @PostMapping("/api/missions/{id}/rate")
    public String rateMission(@PathVariable Long id) {

        var grpcRequest = MissionRatingRequest.newBuilder()
                .setMissionId(id)
                .build();

        var grpcResponse = analyticsStub.calculateMissionRating(grpcRequest);

        var event = new MissionRatedEvent(
                grpcResponse.getMissionId(),
                grpcResponse.getScore(),
                grpcResponse.getConclusion()
        );

        rabbitTemplate.convertAndSend(
                RabbitMQConfig.COSMOS_ANALYTICS_FANOUT,
                "",
                event
        );

        return "Mission rating: " + grpcResponse.getScore();
    }
}
