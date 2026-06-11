package com.tareas.crud.controllers;

import com.tareas.crud.models.Tarea;
import com.tareas.crud.repositories.TareaRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tareas")
public class TareaController {

    @Autowired
    private TareaRepository tareaRepository;

    @GetMapping
    public List<Tarea> getAllTareas(){
        return tareaRepository.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Tarea createTarea(@Valid @RequestBody Tarea tarea) {
        return tareaRepository.save(tarea);
    }

    @GetMapping("/{id}")
    public Tarea getTareaById(@PathVariable Long id){
        return tareaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarea no encontrada con ID: " + id));
    }

    @PutMapping("/{id}")
    public Tarea updateTarea(@PathVariable Long id,@RequestBody Tarea tareaDetails){
        Tarea tarea = tareaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarea no encontrada con ID: " + id));

        tarea.setTitulo(tareaDetails.getTitulo());
        tarea.setDescripcion(tareaDetails.getDescripcion());
        tarea.setEstado(tareaDetails.getEstado());

        return tareaRepository.save(tarea);
    }

    @DeleteMapping("/{id}")
    public void deleteTarea(@PathVariable Long id){
        Tarea tarea = tareaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarea no encontrada con ID: " + id));
        tareaRepository.delete(tarea);
    }


}
