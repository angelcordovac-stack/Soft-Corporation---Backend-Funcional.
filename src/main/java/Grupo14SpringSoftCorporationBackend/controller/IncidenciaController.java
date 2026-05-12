package Grupo14SpringSoftCorporationBackend.controller;

import Grupo14SpringSoftCorporationBackend.model.Incidencia;
import Grupo14SpringSoftCorporationBackend.service.IncidenciaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/incidencias")
@CrossOrigin(origins = "*")
public class IncidenciaController {

    @Autowired
    private IncidenciaService service;

    // REGISTRAR INCIDENCIA (cualquier usuario del área)
    @PostMapping
    public Incidencia registrar(@RequestBody Incidencia incidencia) {
        return service.registrar(incidencia);
    }

    // LISTAR TODAS
    @GetMapping
    public List<Incidencia> listar() {
        return service.listar();
    }

    // BUSCAR POR ID
    @GetMapping("/{id}")
    public Incidencia buscar(@PathVariable Integer id) {
        return service.buscar(id);
    }

    // TAREAS DE UN TECNICO
    @GetMapping("/tecnico/{idTecnico}")
    public List<Incidencia> tareasDeTecnico(@PathVariable Integer idTecnico) {
        return service.tareasDeTecnico(idTecnico);
    }

    // HISTORIAL DE UN EQUIPO
    @GetMapping("/equipo/{codigoEquipo}")
    public List<Incidencia> historialEquipo(@PathVariable String codigoEquipo) {
        return service.historialEquipo(codigoEquipo);
    }

    // ASIGNAR TECNICO (jefe)
    @PutMapping("/{id}/asignar")
    public Incidencia asignarTecnico(@PathVariable Integer id, @RequestBody Map<String, Integer> body) {
        Integer idTecnico = body.get("idTecnico");
        return service.asignarTecnico(id, idTecnico);
    }

    // SOLUCIONAR INCIDENCIA (técnico)
    @PutMapping("/{id}/solucionar")
    public Incidencia solucionar(@PathVariable Integer id, @RequestBody Map<String, String> body) {
        String tipoSolucion = body.get("tipoSolucion");
        return service.solucionar(id, tipoSolucion);
    }

    // LISTAR PENDIENTES
    @GetMapping("/pendientes")
    public List<Incidencia> pendientes() {
        return service.pendientes();
    }

    // LISTAR SOLUCIONADAS
    @GetMapping("/solucionadas")
    public List<Incidencia> solucionadas() {
        return service.solucionadas();
    }
}