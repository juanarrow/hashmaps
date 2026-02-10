import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class UsersService implements SignIn, SignUp, Me {

    HashMap<String, Session> sessions = new HashMap<>();
    List<User> users;
    HashMap<String, User> usersByEmail;

    public UsersService() {        
        this.users = List.of(
            new User(1, "jlopez", "Juan", "López", "juan.lopez@email.com", "123456"),
            new User(2, "mgarcia", "María", "García", "maria.garcia@email.com", "password"),
            new User(3, "pcastro", "Pedro", "Castro", "pedro.castro@email.com", "qwerty"),
            new User(4, "lfernandez", "Laura", "Fernández", "laura.fernandez@email.com", "abc123"),
            new User(5, "aramos", "Ana", "Ramos", "ana.ramos@email.com", "admin"),
            new User(6, "cnavarro", "Carlos", "Navarro", "carlos.navarro@email.com", "secret"),
            new User(7, "smartin", "Sofía", "Martín", "sofia.martin@email.com", "sofia123"),
            new User(8, "druiz", "David", "Ruiz", "david.ruiz@email.com", "ruizpass")
        );

        this.usersByEmail = new HashMap<>();
        for (User user : users) {
            usersByEmail.put(user.getEmail(), user);
        }
    }

    @Override
    public boolean register(String username, String name, String surname, String email, String password) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'register'");
    }

    private int getRandomValueBetween(int min, int max){
        return (int)(Math.random()*(max-min+1)+min);
    }
    private String generateToken(){
        String token = "";
        for(int i = 0; i < 32; i++){
            int selection = (int)(Math.random()*3);
            switch (selection) {
                case 0:      
                    token += (char)(getRandomValueBetween(48, 57));
                    break;
                case 1:
                    token += (char)(getRandomValueBetween(65, 90));
                    break;
                case 2:
                    token += (char)(getRandomValueBetween(97, 122));
                    break;
                default:
                    break;
            }
        }
        return token;
        
    }

    @Override
    public String login(String email, String password) {
        if(usersByEmail.containsKey(email)) {
            User user = usersByEmail.get(email);
            boolean ret = user.getPassword().equals(password);
            if(ret) {
                String token = generateToken();
                Session session = new Session(user, 3600000, token);
                sessions.put(token, session);
                return token;
            }
        }
        return null;
    }

    @Override
    public User me(String token) {
        return sessions.get(token).getUser();
    }

    @Override
    public boolean logout(String token) {
        if(sessions.containsKey(token)){
            sessions.remove(token);
            return true;
        }
        return false;
    }

    
    
}
