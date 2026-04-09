package com.duoc.fixnow.service;

import com.duoc.fixnow.model.Incidencia;
import com.duoc.fixnow.repository.IncidenciaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
// Quizas son private

public class IncidenciaService {
    @Autowired
    public IncidenciaRepository incidenciaRepository;
    //Obtiene todos los incidentes
    public ResponseEntity<?> getLista(){return incidenciaRepository.listarIncidencias();}
    //Agrega un incidente
    public ResponseEntity<?> addIncidencia(Incidencia incidencia) {return incidenciaRepository.agregarIncidencia(incidencia);}
    //Elimina un incidente
    public ResponseEntity<?> deleteIncidencia(Integer id){return incidenciaRepository.eliminarIncidente(id);}
    //Busca un incidente por id
    public ResponseEntity<?> getById(Integer id){return incidenciaRepository.buscarIncidenciaPorId(id);}
    //Busca todos los incidentes con el mismo estado
    public ResponseEntity<?> getByEstado(String estado){return incidenciaRepository.buscarPorEstado(estado);}
    //Actualiza un incidente, se debe proporcionar un id y todos los datos
    public ResponseEntity<?> updateIncidente(Integer id, Incidencia incidencia){return incidenciaRepository.actualizarIncidencia(id,incidencia);}
}
