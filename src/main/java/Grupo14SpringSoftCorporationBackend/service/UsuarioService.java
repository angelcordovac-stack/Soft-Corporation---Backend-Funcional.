package Grupo14SpringSoftCorporationBackend.service;

import Grupo14SpringSoftCorporationBackend.model.Usuario;
import Grupo14SpringSoftCorporationBackend.repository.UsuarioRepository;
import Grupo14SpringSoftCorporationBackend.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository repo;

    @Autowired
    private JwtUtil jwtUtil;

    /**
     * LOGIN - devuelve token + datos del usuario.
     * El frontend necesita idUsuario, nombreCompleto, correo, idPerfil
     * para construir el menu dinamico por rol.
     */
    public Map<String, Object> login(String correo, String password) {
        Usuario u = repo.findByCorreo(correo).orElse(null);

        if (u != null && u.getPasswordHash().equals(password)) {
            String token = jwtUtil.generateToken(u.getCorreo(), u.getIdUsuario(), u.getIdPerfil());

            Map<String, Object> response = new HashMap<>();
            response.put("token", token);
            response.put("idUsuario", u.getIdUsuario());
            response.put("nombreCompleto", u.getNombreCompleto());
            response.put("correo", u.getCorreo());
            response.put("idPerfil", u.getIdPerfil());
            response.put("activo", u.getActivo());
            // Etiqueta visible del rol (Jefe/Tecnico/Sistemas)
            response.put("perfil", switch (u.getIdPerfil()) {
                case 1 -> "Jefe";
                case 2 -> "Tecnico";
                case 3 -> "Sistemas";
                default -> "Usuario";
            });

            return response;
        }
        return null;
    }

    // LISTAR
    public List<Usuario> listar() {
        return repo.findAll();
    }

    // BUSCAR
    public Usuario buscar(Integer id) {
        return repo.findById(id).orElse(null);
    }

    // BUSCAR POR CORREO
    public Usuario buscarPorCorreo(String correo) {
        return repo.findByCorreo(correo).orElse(null);
    }

    // GUARDAR
    public Usuario guardar(Usuario usuario) {
        return repo.save(usuario);
    }

    // ELIMINAR
    public void eliminar(Integer id) {
        repo.deleteById(id);
    }
}
