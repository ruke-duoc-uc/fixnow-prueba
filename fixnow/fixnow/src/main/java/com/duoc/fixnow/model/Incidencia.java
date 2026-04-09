package com.duoc.fixnow.model;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
public class Incidencia {
    // Agregar metodo de autoescaldo
    /* se utiliza un numero que aumenta a medida que se agregan nuevos
    incidentes, permitiendo un escalado automatico
     */
    private static int contador = 1;
    private List<String> estados = new ArrayList<>();
    private List<String> prioridades = new ArrayList<>();
    // No logre implementar esto a tiempo
    // Las listas eran la unica forma que se me ocurrio para forzar estados y prioridades
    private Incidencia(){
        estados.add("BAJA");estados.add("MEDIA");estados.add("ALTA");estados.add("CRITICA");
        prioridades.add("ABIERTO");prioridades.add("ENPROCESO");prioridades.add("RESUELTA");
        prioridades.add("CERRADA");
    }
    private Integer id;

    private String titulo;

    private String descripcion;

    private String estado;

    private String prioridad;

    private String usuarioReportante;

    private LocalDate fechaRegistro;
 //Debido a la automatizacion de arriba, no solicito el id en el constructor
    public Incidencia(String titulo, String descripcion, String estado, String prioridad, String usuarioReportante) {
        this.id = contador++;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.estado = estado.toUpperCase();
        this.prioridad = prioridad.toUpperCase();
        this.usuarioReportante = usuarioReportante;
        this.fechaRegistro = LocalDate.now() ;
    }

}
