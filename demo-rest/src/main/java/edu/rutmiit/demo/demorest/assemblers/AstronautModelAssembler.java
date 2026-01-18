package edu.rutmiit.demo.demorest.assemblers;

import edu.rutmiit.demo.cosmosapicontract.dto.AstronautResponse;
import edu.rutmiit.demo.demorest.controllers.AstronautController;
import edu.rutmiit.demo.demorest.controllers.MissionController;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@Component
public class AstronautModelAssembler
        implements RepresentationModelAssembler<AstronautResponse, EntityModel<AstronautResponse>> {

    @Override
    public EntityModel<AstronautResponse> toModel(AstronautResponse astronaut) {
        return EntityModel.of(astronaut,
                linkTo(methodOn(AstronautController.class)
                        .getAstronautById(astronaut.getId())).withSelfRel(),
                linkTo(methodOn(MissionController.class)
                        .getAllMissions(astronaut.getId(), 0, 10)).withRel("missions"),
                linkTo(methodOn(AstronautController.class)
                        .getAllAstronauts()).withRel("collection")
        );
    }

    @Override
    public CollectionModel<EntityModel<AstronautResponse>> toCollectionModel(
            Iterable<? extends AstronautResponse> entities) {
        return RepresentationModelAssembler.super.toCollectionModel(entities)
                .add(linkTo(methodOn(AstronautController.class)
                        .getAllAstronauts()).withSelfRel());
    }
}
