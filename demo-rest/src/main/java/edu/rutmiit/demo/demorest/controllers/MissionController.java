package edu.rutmiit.demo.demorest.controllers;

import edu.rutmiit.demo.cosmosapicontract.dto.MissionRequest;
import edu.rutmiit.demo.cosmosapicontract.dto.MissionResponse;
import edu.rutmiit.demo.cosmosapicontract.dto.PagedResponse;
import edu.rutmiit.demo.cosmosapicontract.dto.UpdateMissionRequest;
import edu.rutmiit.demo.cosmosapicontract.endpoints.MissionApi;
import edu.rutmiit.demo.demorest.assemblers.MissionModelAssembler;
import edu.rutmiit.demo.demorest.service.MissionService;
import io.micrometer.observation.annotation.Observed;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.data.domain.*;
import org.springframework.data.web.PagedResourcesAssembler;
import org.springframework.hateoas.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Observed(name = "mission.controller")
public class MissionController implements MissionApi {

    private final MissionService missionService;
    private final MissionModelAssembler assembler;
    private final PagedResourcesAssembler<MissionResponse> pagedAssembler;

    public MissionController(MissionService missionService,
                             MissionModelAssembler assembler,
                             PagedResourcesAssembler<MissionResponse> pagedAssembler) {
        this.missionService = missionService;
        this.assembler = assembler;
        this.pagedAssembler = pagedAssembler;
    }

    @Override
    public EntityModel<MissionResponse> getMissionById(Long id) {
        return assembler.toModel(missionService.findById(id));
    }

    @Override
    public PagedModel<EntityModel<MissionResponse>> getAllMissions(
            Long astronautId, int page, int size) {

        PagedResponse<MissionResponse> response =
                missionService.findAll(astronautId, page, size);

        Page<MissionResponse> springPage = new PageImpl<>(
                response.content(),
                PageRequest.of(response.pageNumber(), response.pageSize()),
                response.totalElements()
        );

        return pagedAssembler.toModel(springPage, assembler);
    }

    @Override
    public ResponseEntity<EntityModel<MissionResponse>> createMission(
            MissionRequest request) {

        var created = missionService.create(request);
        var model = assembler.toModel(created);

        return ResponseEntity
                .created(model.getRequiredLink("self").toUri())
                .body(model);
    }

    @Override
    public EntityModel<MissionResponse> updateMission(Long id, @Valid UpdateMissionRequest request) {
        MissionResponse updatedMission = missionService.update(id, request);

        return assembler.toModel(updatedMission);
    }

    @Override
    public void deleteMission(Long id) {
        missionService.delete(id);
    }
}
