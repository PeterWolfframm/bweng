package at.technikum.bwengproject.dto;

import java.sql.Timestamp;
import java.util.UUID;

public class PostDto {

    private UUID id;
    private String text;
    private Timestamp posted_at;

    public PostDto(String text) {
        this.id = UUID.randomUUID();
        this.text = text;
        this.posted_at = new Timestamp(System.currentTimeMillis());
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public Timestamp getPosted_at() {
        return posted_at;
    }

    public void setPosted_at(Timestamp posted_at) {
        this.posted_at = posted_at;
    }
}
