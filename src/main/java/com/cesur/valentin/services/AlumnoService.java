package com.cesur.valentin.services;

import com.cesur.valentin.models.Alumno;
import com.cesur.valentin.models.Nota;
import com.cesur.valentin.repositories.AlumnoRepository;

import java.util.List;

public class AlumnoService {
    private final AlumnoRepository repository;

    public AlumnoService(AlumnoRepository repository) {
        this.repository = repository;
    }

    public void guardar(Alumno alumno) {
        repository.guardar(alumno);
    }

    public List<Alumno> listarTodos() {
        return repository.listarTodos();
    }

    public List<Alumno> buscarPorNombre(String nombre) {
        return repository.buscarPorNombre(nombre);
    }

    public void insertarDatosPrueba() {
        crearSiNoExiste("Ana García", new Nota("Programación", 8.5), new Nota("Bases de Datos", 7.0), new Nota("Entornos", 9.0));
        crearSiNoExiste("Luis Pérez", new Nota("Programación", 5.5), new Nota("Bases de Datos", 6.0));
        crearSiNoExiste("María López", new Nota("Programación", 9.5), new Nota("Bases de Datos", 9.0), new Nota("Inglés", 8.0));
        crearSiNoExiste("Carlos Ruiz", new Nota("Programación", 4.0), new Nota("Entornos", 6.5), new Nota("Inglés", 7.5));
    }

    private void crearSiNoExiste(String nombre, Nota... notas) {
        boolean existe = repository
                .buscarPorNombre(nombre)
                .stream()
                .anyMatch(alumno -> alumno.getNombre().equalsIgnoreCase(nombre));
        if (existe) {
            return;
        }
        Alumno alumno = new Alumno(nombre);
        for (Nota nota : notas) {
            alumno.addNota(nota);
        }
        repository.guardar(alumno);
    }
}
