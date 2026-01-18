package edu.rutmiit.demo.cosmosapicontract.endpoints;

import edu.rutmiit.demo.cosmosapicontract.dto.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.hateoas.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@Tag(name = "missions", description = "API для работы с космическими миссиями")
@RequestMapping("/api/missions")
public interface MissionApi {

    @GetMapping("/{id}")
    EntityModel<MissionResponse> getMissionById(@PathVariable Long id);

    @Operation(summary = "getAllMissions")
    @GetMapping
    PagedModel<EntityModel<MissionResponse>> getAllMissions(
            @RequestParam(required = false) Long astronautId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    );

    @Operation(summary = "createMission")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    ResponseEntity<EntityModel<MissionResponse>> createMission(
            @Valid @RequestBody MissionRequest request
    );

    @Operation(summary = "updateMission")
    @PutMapping("/{id}")
    EntityModel<MissionResponse> updateMission(
            @PathVariable Long id,
            @Valid @RequestBody UpdateMissionRequest request
    );

    @Operation(summary = "deleteMission")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void deleteMission(@PathVariable Long id);
}
