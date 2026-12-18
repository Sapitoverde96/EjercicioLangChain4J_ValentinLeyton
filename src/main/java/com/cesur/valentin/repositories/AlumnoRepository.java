package com.cesur.valentin.repositories;

import com.cesur.valentin.SessionFactoryProvider;
import com.cesur.valentin.models.Alumno;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class AlumnoRepository {

    public void guardar(Alumno alumno) {
        try (Session session = SessionFactoryProvider.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            try {
                session.persist(alumno);
                transaction.commit();
            } catch (RuntimeException exception) {
                transaction.rollback();
                throw exception;
            }
        }
    }

    public List<Alumno> listarTodos() {
        try (Session session = SessionFactoryProvider.getSessionFactory().openSession()) {
            return session.createQuery(
                    "SELECT DISTINCT a FROM Alumno a LEFT JOIN FETCH a.notas ORDER BY a.id", Alumno.class)
                    .list();
        }
    }

    public List<Alumno> buscarPorNombre(String nombre) {
        try (Session session = SessionFactoryProvider.getSessionFactory().openSession()) {
            return session.createQuery(
                    "SELECT DISTINCT a FROM Alumno a LEFT JOIN FETCH a.notas " +
                    "WHERE LOWER(a.nombre) LIKE LOWER(:nombre) ORDER BY a.id", Alumno.class)
                    .setParameter("nombre", "%" + nombre + "%")
                    .list();
        }
    }
}
