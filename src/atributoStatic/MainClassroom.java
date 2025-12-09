package atributoStatic;

public class MainClassroom {
    public static void main(String[] args) {

        Classroom student1 = new Classroom("Lauti");
        Classroom student2 = new Classroom("Yain");
        Classroom student3 = new Classroom("Nilah");

        student1.showInfo();
        student2.showInfo();
        student3.showInfo();

        // un atributo static lo podemos cambiar si accedemos a la clase
        Classroom.setSchoolName("Escuela 2");
        student1.showInfo();
        student2.showInfo();
        student3.showInfo();


    }
}
