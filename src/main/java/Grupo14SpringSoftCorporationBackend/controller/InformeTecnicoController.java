package Grupo14SpringSoftCorporationBackend.controller;

import Grupo14SpringSoftCorporationBackend.model.InformeTecnico;
import Grupo14SpringSoftCorporationBackend.service.InformeTecnicoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/informes")
@CrossOrigin(origins = "*")
public class InformeTecnicoController {

    @Autowired
    private InformeTecnicoService service;

    // REGISTRAR INFORME
    @PostMapping
    public InformeTecnico registrar(@RequestBody InformeTecnico informe) {
        return service.registrar(informe);
    }

    // LISTAR TODOS
    @GetMapping
    public List<InformeTecnico> listar() {
        return service.listar();
    }

    // BUSCAR POR INCIDENCIA
    @GetMapping("/incidencia/{idIncidencia}")
    public InformeTecnico buscarPorIncidencia(@PathVariable Integer idIncidencia) {
        return service.buscarPorIncidencia(idIncidencia);
    }
}