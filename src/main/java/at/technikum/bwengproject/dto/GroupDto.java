package at.technikum.bwengproject.dto;

import java.sql.Timestamp;
import java.util.UUID;

public class GroupDto {
    private UUID id;
    private Timestamp created_at;
    private String name;

    public GroupDto(String name){
        this.id = UUID.randomUUID();
        this.name = name;
        this.created_at = new Timestamp(System.currentTimeMillis());
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public Timestamp getCreated_at() {
        return created_at;
    }

    public void setCreated_at(Timestamp created_at) {
        this.created_at = created_at;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

