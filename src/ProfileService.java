import java.util.ArrayList;
import java.util.List;

public class ProfileService implements CRUD<Profile>{

    List<Profile> profiles = new ArrayList<>();

    public ProfileService(){
        profiles = List.of(
            new Profile(
                1,
                "Desarrollador Java backend, amante del código limpio.",
                "https://example.com/images/jlopez.png"
            ),
            new Profile(
                2,
                "Frontend developer con pasión por UX/UI.",
                "https://example.com/images/mgarcia.jpg"
            ),
            new Profile(
                3,
                "Ingeniero de software y fan del clean code.",
                "https://example.com/images/pcastro.png"
            ),
            new Profile(
                4,
                "Full stack developer. Café primero, código después ☕",
                "https://example.com/images/lfernandez.jpg"
            ),
            new Profile(
                5,
                "QA tester con ojo clínico para los bugs 🐞",
                "https://example.com/images/aramos.png"
            ),
            new Profile(
                6,
                "Arquitecto de software y entusiasta de microservicios.",
                "https://example.com/images/cnavarro.jpg"
            ),
            new Profile(
                7,
                "Desarrolladora mobile y curiosa por nuevas tecnologías.",
                "https://example.com/images/smartin.jpg"
            ),
            new Profile(
                8,
                "Backend developer especializado en APIs REST.",
                "https://example.com/images/druiz.png"
            )
        );
    }

    @Override
    public boolean create(Profile object) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'create'");
    }

    @Override
    public Profile[] requestAll() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'requestAll'");
    }

    @Override
    public Profile[] requestById(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'requestById'");
    }

    @Override
    public Profile update(String id, Profile object) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'update'");
    }

    @Override
    public Profile delete(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'delete'");
    }
}
