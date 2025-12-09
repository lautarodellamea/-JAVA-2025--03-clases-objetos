package relaciones;

public class Person {

    // al pasarle la clase Calculator como parametro me permite usar todos sus metodos (relacion de dependencia)
    public void calculateSum( Calculator calculator){
        int result = calculator.add(5,3);
        System.out.println("Suma = " + result);
    }
}