package grpc.demo;

import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;

@GrpcService
public class AnalyticsServiceImpl
        extends AnalyticsServiceGrpc.AnalyticsServiceImplBase {

    @Override
    public void calculateMissionRating(
            MissionRatingRequest request,
            StreamObserver<MissionRatingResponse> responseObserver) {

        int score = (int) (Math.random() * 100);
        String conclusion = score > 50 ? "SUCCESS" : "RISK";

        MissionRatingResponse response =
                MissionRatingResponse.newBuilder()
                        .setMissionId(request.getMissionId())
                        .setScore(score)
                        .setConclusion(conclusion)
                        .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
