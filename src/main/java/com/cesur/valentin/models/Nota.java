package com.cesur.valentin.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "nota")
@Getter
@Setter
@NoArgsConstructor
@ToString
public class Nota {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String asignatura;

    @Column(nullable = false)
    private double valor;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "alumno_id", nullable = false)
    @ToString.Exclude
    private Alumno alumno;

    public Nota(String asignatura, double valor) {
        this.asignatura = asignatura;
        this.valor = valor;
    }
}
