package Strings;

public class ExampleString {
    public static void main(String[] args) {

        String name = "Lautaro";
        String name2 = "Nicolas";
        String name3 = "Nicolas";

        System.out.println(name);
        System.out.println(name.toUpperCase());

        System.out.println(name==name2);
        System.out.println(name2==name3); // Pool String, al repetir valores solo se deja uno, ambas variables apuntan a la misma direccion de memoria
        // java no repite datos en la memoria

        String name4 = new String("Nicolas"); // si creamos un String con un constructor este queda fuera del Pool String
        System.out.println(name3==name4);


        Person person = new Person("Lautaro", "Della Mea");
        System.out.println(person.toString());

    }
}
