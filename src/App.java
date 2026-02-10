import java.util.HashMap;

public class App {
    public static void menu(){
        System.out.println("1. Iniciar sesión");
        System.out.println("2. Registrarse");
        System.out.println("3. Salir");
    }

    public static void submenu(){
        System.out.println("1. Ver perfil");
        System.out.println("2. Editar perfil");
        System.out.println("3. Cerrar sesión");
    }

    public static int readOption(){
        System.out.print("Seleccione una opción: ");
        return Integer.parseInt(System.console().readLine());
    }
    public static void main(String[] args) throws Exception {
        UsersService usersService = new UsersService();
        int option = 0;
        do{
            menu();
            switch(option = readOption()){
                case 1:
                    String email = System.console().readLine("Email: ");
                    String password = System.console().readLine("Password: ");
                    String token ="";
                    if((token = usersService.login(email, password))!=null){
                        do{
                            submenu();
                            switch(option = readOption()){
                                case 1:
                                    User user = usersService.me(token);
                                    System.out.println(user);
                                    break;
                                case 2:
                                    
                                    break;
                                case 3:
                                    usersService.logout(token);
                                    System.out.println("Hasta pronto...");
                                    break;
                                default:
                            }

                        }while(option!= 3);
                        option = 0;
                    }                        
                    else
                        System.out.println("Email o contraseña incorrectos");
                    break;
                case 2:
                    break;
                case 3:
                    break;
                default:
            }
        }while(option != 3);
        

    }
}
