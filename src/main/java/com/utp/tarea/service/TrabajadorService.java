package com.utp.tarea.service;

import com.utp.tarea.model.Trabajador;
import com.utp.tarea.repository.TrabajadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class TrabajadorService {
    
    @Autowired
    private TrabajadorRepository trabajadorRepository;
    
    public List<Trabajador> obtenerTodos() {
        return trabajadorRepository.findAll();
    }
    
    public Optional<Trabajador> obtenerPorId(Long id) {
        return trabajadorRepository.findById(id);
    }
    
    public Optional<Trabajador> obtenerPorDni(String dni) {
        return trabajadorRepository.findByDni(dni);
    }
    
    public List<Trabajador> obtenerPorRol(String rol) {
        return trabajadorRepository.findByRol(rol);
    }
    
    // Buscar trabajadores por nombre
    public List<Trabajador> buscarPorNombre(String nombre) {
        return trabajadorRepository.findByNombreContainingIgnoreCase(nombre);
    }
    
    // Guardar o actualizar trabajador
    public Trabajador guardar(Trabajador trabajador) {
        System.out.println("===== SERVICE: Inicio guardar =====");
        System.out.println("Trabajador a guardar: " + trabajador);

        // Validar que no exista otro trabajador con el mismo DNI
        if (trabajador.getId() == null && trabajadorRepository.existsByDni(trabajador.getDni())) {
            throw new IllegalArgumentException("Ya existe un trabajador con el DNI: " + trabajador.getDni());
        }
        
        System.out.println("Validación DNI: OK");

        // Validar que no exista otro trabajador con el mismo correo
        if (trabajador.getId() == null && trabajadorRepository.existsByCorreo(trabajador.getCorreo())) {
            throw new IllegalArgumentException("Ya existe un trabajador con el correo: " + trabajador.getCorreo());
        }
        System.out.println("Validación correo: OK");
        
        // Si es una actualización, verificar que DNI y correo no estén en uso por otro trabajador
        if (trabajador.getId() != null) {
            Optional<Trabajador> existentePorDni = trabajadorRepository.findByDni(trabajador.getDni());
            if (existentePorDni.isPresent() && !existentePorDni.get().getId().equals(trabajador.getId())) {
                throw new IllegalArgumentException("El DNI ya está en uso por otro trabajador");
            }
            
            Optional<Trabajador> existentePorCorreo = trabajadorRepository.findByCorreo(trabajador.getCorreo());
            if (existentePorCorreo.isPresent() && !existentePorCorreo.get().getId().equals(trabajador.getId())) {
                throw new IllegalArgumentException("El correo ya está en uso por otro trabajador");
            }
        }
        
        System.out.println("===== SERVICE: Guardando en BD =====");
        Trabajador guardado = trabajadorRepository.save(trabajador);
        System.out.println("===== SERVICE: Guardado exitoso con ID: " + guardado.getId() + " =====");

        return guardado;
    }
    
    // Actualizar trabajador existente
    public Trabajador actualizar(Long id, Trabajador trabajadorActualizado) {
        return trabajadorRepository.findById(id)
            .map(trabajador -> {
                trabajador.setNombre(trabajadorActualizado.getNombre());
                trabajador.setDni(trabajadorActualizado.getDni());
                trabajador.setRol(trabajadorActualizado.getRol());
                trabajador.setCorreo(trabajadorActualizado.getCorreo());
                trabajador.setObservacion(trabajadorActualizado.getObservacion());
                return trabajadorRepository.save(trabajador);
            })
            .orElseThrow(() -> new RuntimeException("Trabajador no encontrado con id: " + id));
    }
    
    // Eliminar trabajador por ID
    public void eliminar(Long id) {
        if (!trabajadorRepository.existsById(id)) {
            throw new RuntimeException("Trabajador no encontrado con id: " + id);
        }
        trabajadorRepository.deleteById(id);
    }
    
    // Verificar si existe un trabajador
    public boolean existe(Long id) {
        return trabajadorRepository.existsById(id);
    }
    
    // Contar total de trabajadores
    public long contarTodos() {
        return trabajadorRepository.count();
    }
}