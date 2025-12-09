package bloqueStatic;

public class ConfigurationDB {

    // dentro de un bloque estatico no puede haber atributos de instancia
    static String URL;
    static String USER;

    static {
        URL = "jdbc:mysql://localhost:3306/mi_db";
        USER = "admin";
        System.out.println("Configuracion cargada...");
    }

    public static void main(String[] args) {
        System.out.println(URL);
        System.out.println(USER);
    }
}
