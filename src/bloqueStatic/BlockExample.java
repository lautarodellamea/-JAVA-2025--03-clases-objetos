package bloqueStatic;

public class BlockExample {

    // el bloque estatico es un bloque de codigo dentro de una clase que se ejecuta una unica vez cuando la clase se carga en memoria antes
    // de que se cree cualquier objeto y antes de que se ejecute el main
    // normalmente se usan en clases de configuracion
    static {
        System.out.println("Bloque estatico ejecutado...");
    }

    public static void main(String[] args) {
        System.out.println("Hola Mundo");
    }
}
