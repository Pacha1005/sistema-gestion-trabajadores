package com.utp.tarea.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.utp.tarea.model.Role;
import com.utp.tarea.repository.RoleRepository;

@Service
@Transactional
public class RoleService {
    
    @Autowired
    private RoleRepository roleRepository;
    
    public List<Role> obtenerTodos() {
        return roleRepository.findAll();
    }
    
    public Optional<Role> obtenerPorId(Long id) {
        return roleRepository.findById(id);
    }
    
    public Optional<Role> obtenerPorNombre(String nombre) {
        return roleRepository.findByNombre(nombre);
    }
    
    public Role guardar(Role role) {
        return roleRepository.save(role);
    }
    
    public Role actualizar(Long id, Role roleActualizado) {
        return roleRepository.findById(id)
            .map(role -> {
                role.setNombre(roleActualizado.getNombre());
                return roleRepository.save(role);
            })
            .orElseThrow(() -> new RuntimeException("Role no encontrado"));
    }
    
    public void eliminar(Long id) {
        if (!roleRepository.existsById(id)) {
            throw new RuntimeException("Role no encontrado");
        }
        roleRepository.deleteById(id);
    }
}
