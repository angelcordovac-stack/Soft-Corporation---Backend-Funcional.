package Grupo14SpringSoftCorporationBackend.controller;

import Grupo14SpringSoftCorporationBackend.model.DiccionarioFallas;
import Grupo14SpringSoftCorporationBackend.service.DiccionarioFallasService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/fallas")
@CrossOrigin(origins = "*")
public class DiccionarioFallasController {

    @Autowired
    private DiccionarioFallasService service;

    // REGISTRAR FALLA
    @PostMapping
    public DiccionarioFallas registrar(@RequestBody DiccionarioFallas falla) {
        return service.registrar(falla);
    }

    // LISTAR TODAS
    @GetMapping
    public List<DiccionarioFallas> listar() {
        return service.listar();
    }

    // BUSCAR POR PALABRA CLAVE
    @GetMapping("/buscar")
    public List<DiccionarioFallas> buscar(@RequestParam String keyword) {
        return service.buscar(keyword);
    }
}