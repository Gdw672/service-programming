package edu.rutmiit.demo.demorest.assemblers;

import edu.rutmiit.demo.cosmosapicontract.dto.MissionResponse;
import edu.rutmiit.demo.demorest.controllers.AstronautController;
import edu.rutmiit.demo.demorest.controllers.MissionController;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@Component
public class MissionModelAssembler
        implements RepresentationModelAssembler<MissionResponse, EntityModel<MissionResponse>> {

    @Override
    public EntityModel<MissionResponse> toModel(MissionResponse mission) {
        return EntityModel.of(mission,
                linkTo(methodOn(MissionController.class)
                        .getMissionById(mission.getId())).withSelfRel(),
                linkTo(methodOn(AstronautController.class)
                        .getAstronautById(mission.getCommander().getId())).withRel("commander"),
                linkTo(methodOn(MissionController.class)
                        .getAllMissions(null, 0, 10)).withRel("collection")
        );
    }
}


