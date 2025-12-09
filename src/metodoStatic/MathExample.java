package metodoStatic;

public class MathExample {

    // metodo static: se usan por lo general para utilidades, helpers, funcionalidades independiente de nuestra app, pero nos ayuda a resolver problematicas.
    public static int add(int number1, int number2){
        return number1 + number2;
    };

    // no static, no puedo llamarlo de la clase, sino que debo llamarlo desde una instancia/objeto de esta
    public int substract(int number1, int number2){
        return number1 - number2;
    };

}
