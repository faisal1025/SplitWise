package entity;

public class User {
    private String id;
    private String name;
    private String bio;
    private String profilePic;

    public User(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public User(String id, String name, String bio, String profilePic) {
        this.id = id;
        this.name = name;
        this.bio = bio;
        this.profilePic = profilePic;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getProfilePic() {
        return profilePic;
    }

    public void setProfilePic(String profilePic) {
        this.profilePic = profilePic;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
