package edu.rutmiit.demo.demorest.graphql;

import com.netflix.graphql.dgs.*;
import edu.rutmiit.demo.cosmosapicontract.dto.AstronautRequest;
import edu.rutmiit.demo.cosmosapicontract.dto.AstronautResponse;
import edu.rutmiit.demo.demorest.service.AstronautService;

import java.util.List;
import java.util.Map;

@DgsComponent
public class AstronautDataFetcher {

    private final AstronautService astronautService;

    public AstronautDataFetcher(AstronautService astronautService) {
        this.astronautService = astronautService;
    }

    @DgsQuery
    public List<AstronautResponse> astronauts() {
        return astronautService.findAll();
    }

    @DgsQuery
    public AstronautResponse astronautById(@InputArgument Long id) {
        return astronautService.findById(id);
    }

    @DgsMutation
    public AstronautResponse createAstronaut(@InputArgument("input") Map<String, String> input) {
        AstronautRequest request = new AstronautRequest(
                input.get("firstName"),
                input.get("lastName"),
                input.get("rank")
        );
        return astronautService.create(request);
    }

    @DgsMutation
    public Long deleteAstronaut(@InputArgument Long id) {
        astronautService.delete(id);
        return id;
    }
}
