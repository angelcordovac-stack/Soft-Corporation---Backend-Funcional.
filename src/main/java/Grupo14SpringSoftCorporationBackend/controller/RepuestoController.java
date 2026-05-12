package Grupo14SpringSoftCorporationBackend.controller;

import Grupo14SpringSoftCorporationBackend.model.Repuesto;
import Grupo14SpringSoftCorporationBackend.service.RepuestoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/repuestos")
@CrossOrigin(origins = "*")
public class RepuestoController {

    @Autowired
    private RepuestoService service;

    // SOLICITAR REPUESTO
    @PostMapping
    public Repuesto solicitar(@RequestBody Repuesto repuesto) {
        return service.solicitar(repuesto);
    }

    // LISTAR TODOS
    @GetMapping
    public List<Repuesto> listar() {
        return service.listar();
    }

    // SOLICITADOS
    @GetMapping("/solicitados")
    public List<Repuesto> solicitados() {
        return service.solicitados();
    }

    // ENTREGADOS
    @GetMapping("/entregados")
    public List<Repuesto> entregados() {
        return service.entregados();
    }

    // MARCAR COMO ENTREGADO
    @PutMapping("/{id}/entregar")
    public Repuesto marcarEntregado(@PathVariable Integer id) {
        return service.marcarEntregado(id);
    }
}