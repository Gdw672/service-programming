package edu.rutmiit.demo.demorest.controllers;

import edu.rutmiit.demo.cosmosapicontract.dto.AstronautRequest;
import edu.rutmiit.demo.cosmosapicontract.dto.AstronautResponse;
import edu.rutmiit.demo.cosmosapicontract.endpoints.AstronautApi;
import edu.rutmiit.demo.demorest.assemblers.AstronautModelAssembler;
import edu.rutmiit.demo.demorest.service.AstronautService;
import io.micrometer.observation.annotation.Observed;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@Observed(name = "astronaut.controller")
public class AstronautController implements AstronautApi {

    private final AstronautService astronautService;
    private final AstronautModelAssembler assembler;

    public AstronautController(AstronautService astronautService,
                               AstronautModelAssembler assembler) {
        this.astronautService = astronautService;
        this.assembler = assembler;
    }

    @Override
    public CollectionModel<EntityModel<AstronautResponse>> getAllAstronauts() {
        List<AstronautResponse> astronauts = astronautService.findAll();
        return assembler.toCollectionModel(astronauts);
    }

    @Override
    public EntityModel<AstronautResponse> getAstronautById(Long id) {
        return assembler.toModel(astronautService.findById(id));
    }

    @Override
    public ResponseEntity<EntityModel<AstronautResponse>> createAstronaut(
            AstronautRequest request) {

        var created = astronautService.create(request);
        var model = assembler.toModel(created);

        return ResponseEntity
                .created(model.getRequiredLink("self").toUri())
                .body(model);
    }

    @Override
    public EntityModel<AstronautResponse> updateAstronaut(
            Long id, AstronautRequest request) {
        return assembler.toModel(astronautService.update(id, request));
    }

    @Override
    public void deleteAstronaut(Long id) {
        astronautService.delete(id);
    }
}
