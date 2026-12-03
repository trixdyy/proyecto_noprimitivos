public class Ejercicio5 {
    public static void main(String[] args) {
        Curso curso = new Curso();
        curso.nombre = "Programación";

        Estudiante e1 = new Estudiante();
        e1.nombre = "Laura";

        Estudiante e2 = new Estudiante();
        e2.nombre = "Pedro";

        Estudiante e3 = new Estudiante();
        e3.nombre = "María";

        curso.estudiantes.add(e1);
        curso.estudiantes.add(e2);
        curso.estudiantes.add(e3);

        System.out.println("Curso: " + curso.nombre);
        for (int i = 0; i < curso.estudiantes.size(); i++) {
            System.out.println(curso.estudiantes.get(i).nombre);
        }
    }
}
