package edu.rutmiit.demo.cosmosrest.controllers;

import edu.rutmiit.demo.demorest.controllers.AstronautController;
import edu.rutmiit.demo.demorest.controllers.MissionController;
import org.springframework.hateoas.RepresentationModel;
import org.springframework.web.bind.annotation.*;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/api")
public class RootController {

    @GetMapping
    public RepresentationModel<?> root() {
        RepresentationModel<?> model = new RepresentationModel<>();
        model.add(
                linkTo(methodOn(AstronautController.class)
                        .getAllAstronauts()).withRel("astronauts"),
                linkTo(methodOn(MissionController.class)
                        .getAllMissions(null, 0, 10)).withRel("missions")
        );
        return model;
    }
}
