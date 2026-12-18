package com.cesur.valentin;

import com.cesur.valentin.models.Alumno;
import com.cesur.valentin.repositories.AlumnoRepository;
import com.cesur.valentin.services.AlumnoService;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        AlumnoService service = new AlumnoService(new AlumnoRepository());
        try {
            service.insertarDatosPrueba();

            System.out.println("=== Todos los alumnos ===");
            mostrar(service.listarTodos());

            String busqueda = "mar";
            System.out.println("\n=== Búsqueda por nombre: \"" + busqueda + "\" ===");
            mostrar(service.buscarPorNombre(busqueda));
        } finally {
            SessionFactoryProvider.getSessionFactory().close();
        }
    }

    private static void mostrar(List<Alumno> alumnos) {
        if (alumnos.isEmpty()) {
            System.out.println("(sin resultados)");
        }
        for (Alumno alumno : alumnos) {
            System.out.println(alumno.getNombre());
            alumno.getNotas().forEach(n ->
                    System.out.println("   - " + n.getAsignatura() + ": " + n.getValor()));
        }
    }
}
