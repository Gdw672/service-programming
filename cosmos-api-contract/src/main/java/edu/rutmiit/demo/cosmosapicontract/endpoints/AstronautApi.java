package edu.rutmiit.demo.cosmosapicontract.endpoints;

import edu.rutmiit.demo.cosmosapicontract.dto.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.hateoas.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@Tag(name = "astronauts", description = "API для работы с астронавтами")
@RequestMapping("/api/astronauts")
public interface AstronautApi {

    @GetMapping
    CollectionModel<EntityModel<AstronautResponse>> getAllAstronauts();

    @Operation(summary = "getAstronautById")
    @GetMapping("/{id}")
    EntityModel<AstronautResponse> getAstronautById(@PathVariable Long id);

    @Operation(summary = "createAstronaut")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    ResponseEntity<EntityModel<AstronautResponse>> createAstronaut(
            @Valid @RequestBody AstronautRequest request
    );

    @Operation(summary = "updateAstronaut")
    @PutMapping("/{id}")
    EntityModel<AstronautResponse> updateAstronaut(
            @PathVariable Long id,
            @Valid @RequestBody AstronautRequest request
    );

    @Operation(summary = "deleteAstronaut")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void deleteAstronaut(@PathVariable Long id);
}
