package edu.rutmiit.demo.cosmosapicontract.dto;

import org.springframework.hateoas.RepresentationModel;
import org.springframework.hateoas.server.core.Relation;

import java.util.Objects;

@Relation(collectionRelation = "astronauts", itemRelation = "astronaut")
public class AstronautResponse extends RepresentationModel<AstronautResponse> {

    private final Long id;
    private final String firstName;
    private final String lastName;
    private final String rank;

    public AstronautResponse(Long id, String firstName, String lastName, String rank) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.rank = rank;
    }

    public Long getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getRank() { return rank; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof AstronautResponse that)) return false;
        if (!super.equals(o)) return false;
        return Objects.equals(id, that.id)
                && Objects.equals(firstName, that.firstName)
                && Objects.equals(lastName, that.lastName)
                && Objects.equals(rank, that.rank);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), id, firstName, lastName, rank);
    }
}
