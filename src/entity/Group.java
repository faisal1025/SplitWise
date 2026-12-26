package entity;

import java.util.ArrayList;
import java.util.List;

public class Group {

    private final String groupId;
    private final List<Participant> participants;
    private String title;
    private String desc;
    private final User createdBy;
    private String imageUrl;

    private Group(GroupBuilder builder) {
        this.groupId = builder.groupId;
        this.participants = builder.participants == null ?
                new ArrayList<>() : builder.participants;
        this.title = builder.title;
        this.desc = builder.desc;
        this.createdBy = builder.createdBy;
        this.imageUrl = builder.imageUrl;

        this.participants.add(new Participant(this.createdBy.getId(), Role.ADMIN));
    }

    static class GroupBuilder {
        private String groupId;
        private List<Participant> participants;
        private String title;
        private String desc;
        private User createdBy;
        private String imageUrl;

        public GroupBuilder setId(String groupId) {
            this.groupId = groupId;
            return this;
        }

        public GroupBuilder setParticipants(List<Participant> participants) {
            this.participants = participants;
            return this;
        }
        public GroupBuilder setTitle(String title) {
            this.title = title;
            return this;
        }

        public GroupBuilder setDesc(String desc) {
            this.desc = desc;
            return this;
        }

        public GroupBuilder setCreatedBy(User createdBy) {
            this.createdBy = createdBy;
            return this;
        }

        public GroupBuilder setImageUrl(String imageUrl) {
            this.imageUrl = imageUrl;
            return this;
        }

        public Group build() {
            return new Group(this);
        }
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
}
