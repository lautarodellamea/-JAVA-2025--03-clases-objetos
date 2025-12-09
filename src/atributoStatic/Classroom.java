package atributoStatic;

public class Classroom {

    // atributo de instancia
    private String studentName;

    // atributo de clase
    private static String schoolName = "Escuela Tecnica N° 1"; // el static lo van a compartir todos los objetos, no lo puedo poner en el constructor

    public Classroom(String studentName) {
        this.studentName = studentName;
    }

    public void showInfo(){
        System.out.println("Alumno: " + studentName + " Escuela: " + schoolName);
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public static String getSchoolName() {
        return schoolName;
    }

    public static void setSchoolName(String schoolName) {
        Classroom.schoolName = schoolName;
    }
}
