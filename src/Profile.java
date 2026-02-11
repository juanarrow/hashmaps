public class Profile{
    private int userId;
    private String name;
    private String surname;
    private String bio;
    private String profilePictureUrl;

    public Profile(int userId, String name, String surname, String bio, String profilePictureUrl) {        
        this.userId = userId;
        this.name = name;
        this.surname = surname;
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

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

     @Override
    public String toString() {
        return String.format("""                
                Nombre: %s
                Apellido: %s
                Biografía: %s
                URL de la foto de perfil: %s
                """, name, surname, bio, profilePictureUrl);
    }
    
}
