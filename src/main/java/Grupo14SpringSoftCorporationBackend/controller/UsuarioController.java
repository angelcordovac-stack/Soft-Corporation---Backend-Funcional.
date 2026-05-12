package Grupo14SpringSoftCorporationBackend.controller;

import Grupo14SpringSoftCorporationBackend.model.Usuario;
import Grupo14SpringSoftCorporationBackend.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioController {

    @Autowired
    private UsuarioService service;

    // LOGIN
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Usuario user) {
        Map<String, Object> resultado = service.login(user.getCorreo(), user.getPasswordHash());

        if (resultado != null) {
            return ResponseEntity.ok(resultado);
        } else {
            return ResponseEntity.status(401).body("ERROR: Credenciales inválidas");
        }
    }

    // LISTAR TODOS
    @GetMapping
    public List<Usuario> listarUsuarios() {
        return service.listar();
    }

    // BUSCAR POR ID
    @GetMapping("/{id}")
    public Usuario obtenerUsuario(@PathVariable Integer id) {
        return service.buscar(id);
    }

    // CREAR USUARIO
    @PostMapping
    public Usuario crearUsuario(@RequestBody Usuario usuario) {
        return service.guardar(usuario);
    }

    // ACTUALIZAR USUARIO
    @PutMapping("/{id}")
    public Usuario actualizarUsuario(@PathVariable Integer id, @RequestBody Usuario usuario) {
        usuario.setIdUsuario(id);
        return service.guardar(usuario);
    }

    // ELIMINAR USUARIO
    @DeleteMapping("/{id}")
    public String eliminarUsuario(@PathVariable Integer id) {
        service.eliminar(id);
        return "Usuario eliminado correctamente";
    }
}