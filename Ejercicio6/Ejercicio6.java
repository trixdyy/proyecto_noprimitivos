public class Ejercicio6 {
    public static void main(String[] args) {
        Curso curso = new Curso();
        curso.nombre = "Desarrollo Web";

        Estudiante e1 = new Estudiante();
        e1.nombre = "Andrés";
        e1.jornada = Jornada.MANANA;

        Estudiante e2 = new Estudiante();
        e2.nombre = "Camila";
        e2.jornada = Jornada.TARDE;

        Estudiante e3 = new Estudiante();
        e3.nombre = "Mateo";
        e3.jornada = Jornada.NOCHE;

        Estudiante e4 = new Estudiante();
        e4.nombre = "Valentina";
        e4.jornada = Jornada.TARDE;

        curso.estudiantes.add(e1);
        curso.estudiantes.add(e2);
        curso.estudiantes.add(e3);
        curso.estudiantes.add(e4);

        System.out.println("Estudiantes de la jornada TARDE:");
        for (int i = 0; i < curso.estudiantes.size(); i++) {
            if (curso.estudiantes.get(i).jornada == Jornada.TARDE) {
                System.out.println(curso.estudiantes.get(i).nombre);
            }
        }
    }
}
