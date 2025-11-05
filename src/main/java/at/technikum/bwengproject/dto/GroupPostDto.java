package at.technikum.bwengproject.dto;

import java.util.UUID;

public class GroupPostDto {
    private UUID id;
    private UUID groupId;
    private UUID postId;

    public GroupPostDto(UUID groupId, UUID postId){
        this.id = UUID.randomUUID();
        this.groupId = groupId;
        this.postId = postId;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getGroupId() {
        return groupId;
    }

    public void setGroupId(UUID groupId) {
        this.groupId = groupId;
    }

    public UUID getPostId() {
        return postId;
    }

    public void setPostId(UUID postId) {
        this.postId = postId;
    }








}
