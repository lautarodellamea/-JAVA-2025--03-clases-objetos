package metodoStatic;

public class MainMath {
    public static void main(String[] args) {

        int result = MathExample.add(2,2); // para acceder a un metodoe static es directamente desde la clase
        System.out.println("La suma es " + result);

        MathExample mathExample = new MathExample();
        int result2 = mathExample.substract(2,5);
        System.out.println("La resta es " + result2);


        MathExample mathExample2 = new MathExample();
        int result3 = mathExample.substract(2,5);
        System.out.println("La resta es " + result3);

        // en java los metodos de una clase por mas que tengamos mil instancias nunca se duplican, lo que si se duplican son los atributos
        // ya que cada instancia tiene su copia de atributos
        // los metodos se reutilizan, el codigo del metodo se guarda una sola vez en memoria en una zona que se denomina meta space (segun la version de java)


    }
}
