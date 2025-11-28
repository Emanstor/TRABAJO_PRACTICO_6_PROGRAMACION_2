package tp6;

public class MainUniversidad {
    public static void main(String[] args) {
        Universidad uni = new Universidad("UTN");

        Profesor prof1 = new Profesor("PR001","Ana López","Programación");
        Profesor prof2 = new Profesor("PR002","Jorge Ruiz","Matemáticas");
        Profesor prof3 = new Profesor("PR003","Marta Gómez","Física");

        Curso c1 = new Curso("C001","Programación I");
        Curso c2 = new Curso("C002","Álgebra");
        Curso c3 = new Curso("C003","Física I");
        Curso c4 = new Curso("C004","Programación II");
        Curso c5 = new Curso("C005","Estadística");

        uni.agregarProfesor(prof1);
        uni.agregarProfesor(prof2);
        uni.agregarProfesor(prof3);

        uni.agregarCurso(c1);
        uni.agregarCurso(c2);
        uni.agregarCurso(c3);
        uni.agregarCurso(c4);
        uni.agregarCurso(c5);

        uni.asignarProfesorACurso("C001","PR001");
        uni.asignarProfesorACurso("C004","PR001");
        uni.asignarProfesorACurso("C002","PR002");
        uni.asignarProfesorACurso("C003","PR003");

        System.out.println("--- Cursos con sus profesores ---");
        uni.listarCursos();

        System.out.println("\n--- Profesores y sus cursos ---");
        uni.listarProfesores();

        System.out.println("\n--- Cambiar profesor de C004 a PR002 ---");
        uni.asignarProfesorACurso("C004","PR002");
        uni.listarCursos();
        uni.listarProfesores();

        System.out.println("\n--- Eliminar curso C005 ---");
        uni.eliminarCurso("C005");
        uni.listarCursos();

        System.out.println("\n--- Eliminar profesor PR003 ---");
        uni.eliminarProfesor("PR003");
        uni.listarProfesores();

        System.out.println("\n--- Reporte: cantidad de cursos por profesor ---");
        uni.reporteCantidadCursosPorProfesor();
    }
}
