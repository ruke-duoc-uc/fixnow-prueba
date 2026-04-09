package com.duoc.fixnow.repository;

import com.duoc.fixnow.model.Incidencia;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Repository
public class IncidenciaRepository {
    public List<Incidencia> listaIncidencias = new ArrayList<>();
    public IncidenciaRepository(){
        listaIncidencias.add(new Incidencia("Titulo","Descripcion","estado","prioridad","Rodolfo"));
    }
    //Los metodos utilizan for para explorar toda la lista de incidentes cuando es necesario
    // Metodos Get
    //Obtiene todos los incidentes
    public ResponseEntity<?> listarIncidencias() {
        try {
            return ResponseEntity.ok(listaIncidencias);
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("No se pudo obtener la lista de incidentes");
        }
    }

    // Agregar excepcion por id nulo
    public ResponseEntity<?> buscarIncidenciaPorId(Integer id){
        try{
            for(Incidencia incidencia : listaIncidencias)
                if (incidencia.getId().equals(id)){
                    return ResponseEntity.ok(incidencia);
                }
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("No existe una incidencia con la id ingresada");
        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error al obtener el incidente");
        }
    }
    public ResponseEntity<?> buscarPorEstado(String estado){
        try{
            ArrayList<Incidencia> listaEstado = new ArrayList<>();
            for (Incidencia incidencia : listaIncidencias){
                if (incidencia.getEstado().equals(estado)){
                    listaEstado.add(incidencia);
                    return ResponseEntity.ok(listaEstado);
                }
            }
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("No se encontraron incidentes con ese estado");
        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error al obtener los incidentes");
        }
    }

    //Agrega un incidente
    public ResponseEntity<?> agregarIncidencia (Incidencia incidencia){
        try {
            listaIncidencias.add(incidencia);
            return ResponseEntity.ok(incidencia);
        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error al agregar el incidente");
        }
    }

    //Actualiza un incidente, se debe proporcionar un id y todos los datos
    public ResponseEntity<?> actualizarIncidencia (Integer id, Incidencia incidenciaActualizada){
        try{
            for(Incidencia incidencia :listaIncidencias){
                if (incidencia.getId().equals(id)){
                    incidencia.setTitulo(incidenciaActualizada.getTitulo());
                    incidencia.setDescripcion(incidenciaActualizada.getDescripcion());
                    incidencia.setEstado(incidenciaActualizada.getEstado());
                    incidencia.setPrioridad(incidenciaActualizada.getPrioridad());
                    incidencia.setUsuarioReportante(incidenciaActualizada.getUsuarioReportante());
                    return ResponseEntity.ok(incidencia);
                }
            }
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("No se encontro un incidente con esa ID");
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("No se pudo actualizar el incidente");
        }
    }

    //Eliminacion
    //Elimina un incidente
    public ResponseEntity<?> eliminarIncidente(Integer id){
        try{
            for (Incidencia incidencia : listaIncidencias){
                if (incidencia.getId().equals(id)){
                    return ResponseEntity.ok(listaIncidencias.remove(incidencia));
                }
            }
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("No se encontro el id ingresado");
        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error al agregar el incidente");
        }
    }
}

