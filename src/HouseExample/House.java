package HouseExample;

public class House {

    // si no ponemos nada delante de estas propiedades (modificador de acceso) por defecto tiene protecciojn (protected) de paquete
    // private int doors; // los atributos privados son solo accesibles dentro de la clase (usaremos getters para acceder a estos)
    private int doors;
    private int windows;
    private double size;

    public House() {
    }

    // apretamos Alt + Insert
    // Sobrecarga
    public House(int doors, int windows, double size) {
        this.doors = doors;
        this.windows = windows;
        this.size = size;
    }

    // Getters y Setterso
    public int getDoors() {
        int doorsVarLocal = 10; // esta variable soloe sta en este contexto del metodo
        return doors;
    }

    public void setDoors(int doors) {
        this.doors = doors;
    }

    public int getWindows() {
        return windows;
    }

    public void setWindows(int windows) {
        this.windows = windows;
    }

    public double getSize() {
        return size;
    }

    public void setSize(double size) {
        this.size = size;
    }

    void openDoor(){
        System.out.println("La puerta esta abierta");
    }

    double calculateArea(){
        return size * size;
    }



}

// si usaramos la clase fuera del paquete tendriamos problemas debemos contemplar lo visto