package Grupo14SpringSoftCorporationBackend.service;

import Grupo14SpringSoftCorporationBackend.model.Incidencia;
import Grupo14SpringSoftCorporationBackend.repository.IncidenciaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class IncidenciaService {

    @Autowired
    private IncidenciaRepository repo;

    public Incidencia registrar(Incidencia incidencia) {
        incidencia.setFechaRegistro(LocalDateTime.now());
        incidencia.setEstado("Pendiente");
        return repo.save(incidencia);
    }

    public List<Incidencia> listar() {
        return repo.findAll();
    }

    public Incidencia buscar(Integer id) {
        return repo.findById(id).orElse(null);
    }

    public List<Incidencia> tareasDeTecnico(Integer idTecnico) {
        return repo.findByIdTecnicoAsignado(idTecnico);
    }

    public List<Incidencia> historialEquipo(String codigoEquipo) {
        return repo.findByCodigoEquipoOrderByFechaRegistroDesc(codigoEquipo);
    }

    public Incidencia asignarTecnico(Integer idIncidencia, Integer idTecnico) {
        Incidencia incidencia = repo.findById(idIncidencia).orElse(null);
        if (incidencia != null) {
            incidencia.setIdTecnicoAsignado(idTecnico);
            incidencia.setFechaAsignacion(LocalDateTime.now());
            return repo.save(incidencia);
        }
        return null;
    }

    public Incidencia solucionar(Integer idIncidencia, String tipoSolucion) {
        Incidencia incidencia = repo.findById(idIncidencia).orElse(null);
        if (incidencia != null) {
            incidencia.setEstado("Solucionado");
            incidencia.setTipoSolucion(tipoSolucion);
            incidencia.setFechaSolucion(LocalDateTime.now());
            return repo.save(incidencia);
        }
        return null;
    }

    public List<Incidencia> pendientes() {
        return repo.findByEstado("Pendiente");
    }

    public List<Incidencia> solucionadas() {
        return repo.findByEstado("Solucionado");
    }
}