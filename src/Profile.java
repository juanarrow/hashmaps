public class Profile extends User {
    private String bio;
    private String profilePictureUrl;

    public Profile(String username, String name, String surname, String email, String password, String bio, String profilePictureUrl) {
        super(username, name, surname, email, password);
        this.bio = bio;
        this.profilePictureUrl = profilePictureUrl;
    }

    public String getBio() {
        return bio;
    }

    public String getProfilePictureUrl() {
        return profilePictureUrl;
    }

     @Override
    public String toString() {
        return String.format("Profile{username=%s, name=%s, surname=%s, email=%s, bio=%s, profilePictureUrl=%s}", 
            getUsername(), getName(), getSurname(), getEmail(), bio, profilePictureUrl);
    }
    
}
