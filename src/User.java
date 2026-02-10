public class User {

    private String username;
    private String name;
    private String surname;
    private String email;
    private String password;

    public User(String username, String name, String surname, String email, String password) {
        this.username = username;
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.password = password;
    }
    
    public String getEmail() {
        return email;
    }

    public String getName() {
        return name;
    }

    public String getPassword() {
        return password;
    }

    public String getSurname() {
        return surname;
    }

    public String getUsername() {
        return username;
    }


    @Override
    public String toString() {
        return String.format("User{username=%s, name=%s, surname=%s, email=%s}", username, name, surname, email);
    }
}

