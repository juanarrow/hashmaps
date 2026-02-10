public class Profile{
    private int userId;
    private String bio;
    private String profilePictureUrl;

    public Profile(int userId, String bio, String profilePictureUrl) {        
        this.userId = userId;
        this.bio = bio;
        this.profilePictureUrl = profilePictureUrl;
    }


    public int getUserId() {
        return userId;
    }
    
    public String getBio() {
        return bio;
    }

    public String getProfilePictureUrl() {
        return profilePictureUrl;
    }

     @Override
    public String toString() {
        return "";
    }
    
}
