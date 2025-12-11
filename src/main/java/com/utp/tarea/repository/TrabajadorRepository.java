package com.utp.tarea.repository;

import com.utp.tarea.model.Trabajador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TrabajadorRepository extends JpaRepository<Trabajador, Long> {
        
    Optional<Trabajador> findByDni(String dni);
    
    Optional<Trabajador> findByCorreo(String correo);
    
    List<Trabajador> findByRol(String rol);
    
    List<Trabajador> findByNombreContainingIgnoreCase(String nombre);
    
    boolean existsByDni(String dni);
    
    boolean existsByCorreo(String correo);
}
