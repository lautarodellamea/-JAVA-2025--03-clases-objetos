package puntoDeEntrada;

public class MainApp {

    // la Java Virtual Machine (JVM), dice que el metodo main va a ser estatico porque la JVM necesita invocarlo sin nececidad
    // de crear una instancia del objeto en este caso MainApp, de esta forma llama al main y ejecuta lo de adentro
    // de esta forma se ahorra crear una instancia y llamar al metodo
    public static void main(String[] args) {
        System.out.println("Hola Mundo!");


        // este es el punto de entrada a mi aplicacion (el metodo de entrada siempre debe ser unico)
        MainApp.sayHello();

    }

    public static void sayHello(){
        System.out.println("Hola, soy la aplicacion principal");
    }


}
