package edu.rutmiit.demo.cosmosapicontract.dto;

import org.springframework.hateoas.RepresentationModel;
import org.springframework.hateoas.server.core.Relation;

import java.time.LocalDateTime;
import java.util.Objects;

@Relation(collectionRelation = "missions", itemRelation = "mission")
public class MissionResponse extends RepresentationModel<MissionResponse> {

    private final Long id;
    private final String name;
    private final String missionCode;
    private final AstronautResponse commander;
    private final LocalDateTime createdAt;

    public MissionResponse(
            Long id,
            String name,
            String missionCode,
            AstronautResponse commander,
            LocalDateTime createdAt
    ) {
        this.id = id;
        this.name = name;
        this.missionCode = missionCode;
        this.commander = commander;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getMissionCode() { return missionCode; }
    public AstronautResponse getCommander() { return commander; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof MissionResponse that)) return false;
        if (!super.equals(o)) return false;
        return Objects.equals(id, that.id)
                && Objects.equals(name, that.name)
                && Objects.equals(missionCode, that.missionCode)
                && Objects.equals(commander, that.commander)
                && Objects.equals(createdAt, that.createdAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), id, name, missionCode, commander, createdAt);
    }
}
