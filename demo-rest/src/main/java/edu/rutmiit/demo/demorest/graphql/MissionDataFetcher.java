package edu.rutmiit.demo.demorest.graphql;

import com.netflix.graphql.dgs.*;
import edu.rutmiit.demo.cosmosapicontract.dto.*;
import edu.rutmiit.demo.demorest.service.MissionService;
import graphql.schema.DataFetchingEnvironment;

import java.util.Map;

@DgsComponent
public class MissionDataFetcher {

    private final MissionService missionService;

    public MissionDataFetcher(MissionService missionService) {
        this.missionService = missionService;
    }

    @DgsQuery
    public MissionResponse missionById(@InputArgument Long id) {
        return missionService.findById(id);
    }

    @DgsQuery
    public PagedResponse<MissionResponse> missions(
            @InputArgument Long astronautId,
            @InputArgument int page,
            @InputArgument int size) {

        return missionService.findAll(astronautId, page, size);
    }

    @DgsData(parentType = "Mission", field = "commander")
    public AstronautResponse commander(DataFetchingEnvironment env) {
        MissionResponse mission = env.getSource();
        return mission.getCommander();
    }

    @DgsMutation
    public MissionResponse createMission(@InputArgument("input") Map<String, Object> input) {
        MissionRequest request = new MissionRequest(
                (String) input.get("name"),
                (String) input.get("missionCode"),
                Long.parseLong(input.get("commanderId").toString())
        );
        return missionService.create(request);
    }

    @DgsMutation
    public Long deleteMission(@InputArgument Long id) {
        missionService.delete(id);
        return id;
    }
}
