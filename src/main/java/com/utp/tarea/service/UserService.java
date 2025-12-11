package com.utp.tarea.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.utp.tarea.model.User;
import com.utp.tarea.repository.UserRepository;

@Service
@Transactional
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
     private PasswordEncoder passwordEncoder;
    // Obtener todos los usuarios
    public List<User> obtenerTodos() {
        return userRepository.findAll();
    }

    // Obtener usuario por ID
    public Optional<User> obtenerPorId(Long id) {
        return userRepository.findById(id);
    }

    // Obtener usuario por username
    public Optional<User> obtenerPorUsername(String username) {
        return userRepository.findByUsername(username);
    }

    // Obtener usuario por email
    public Optional<User> obtenerPorEmail(String email) {
        return userRepository.findByEmail(email);
    }

    // Crear o actualizar usuario
    public User guardar(User user) {

        // CREAR
        if (user.getId() == null) {

            if (userRepository.existsByUsername(user.getUsername())) {
                throw new IllegalArgumentException("Ya existe un usuario con el username: " + user.getUsername());
            }

            if (userRepository.existsByEmail(user.getEmail())) {
                throw new IllegalArgumentException("Ya existe un usuario con el email: " + user.getEmail());
            }

            // Hashear contraseña si no está hasheada
            if (user.getPassword() != null && !user.getPassword().startsWith("$2a$") && !user.getPassword().startsWith("$2b$")) {
                user.setPassword(passwordEncoder.encode(user.getPassword()));
            }
        }
        // ACTUALIZAR
        else {

            Optional<User> existentePorUsername = userRepository.findByUsername(user.getUsername());
            if (existentePorUsername.isPresent() && !existentePorUsername.get().getId().equals(user.getId())) {
                throw new IllegalArgumentException("El username ya está en uso por otro usuario");
            }

            Optional<User> existentePorEmail = userRepository.findByEmail(user.getEmail());
            if (existentePorEmail.isPresent() && !existentePorEmail.get().getId().equals(user.getId())) {
                throw new IllegalArgumentException("El email ya está en uso por otro usuario");
            }

            // Si viene una nueva contraseña, hashearla
            if (user.getPassword() != null && !user.getPassword().isEmpty()) {
                if (!user.getPassword().startsWith("$2a$") && !user.getPassword().startsWith("$2b$")) {
                    user.setPassword(passwordEncoder.encode(user.getPassword()));
                }
            } else {
                // Si no envían password en la actualización, mantener la anterior
                userRepository.findById(user.getId()).ifPresent(u -> user.setPassword(u.getPassword()));
            }
        }

        return userRepository.save(user);
    }

    // Actualizar usando ID y DTO
    public User actualizar(Long id, User userActualizado) {
        return userRepository.findById(id)
            .map(user -> {
                user.setUsername(userActualizado.getUsername());
                user.setEmail(userActualizado.getEmail());

                if (userActualizado.getPassword() != null && !userActualizado.getPassword().isEmpty()) {
                    if (!userActualizado.getPassword().startsWith("$2a$") && !userActualizado.getPassword().startsWith("$2b$")) {
                        user.setPassword(passwordEncoder.encode(userActualizado.getPassword()));
                    } else {
                        user.setPassword(userActualizado.getPassword());
                    }
                }

                return userRepository.save(user);
            })
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado con id: " + id));
    }

    // Eliminar usuario
    public void eliminar(Long id) {
        if (!userRepository.existsById(id)) {
            throw new RuntimeException("Usuario no encontrado con id: " + id);
        }
        userRepository.deleteById(id);
    }

    // Verificar si existe
    public boolean existe(Long id) {
        return userRepository.existsById(id);
    }

    // Contar todos
    public long contarTodos() {
        return userRepository.count();
    }

    // Validar credenciales (para login manual si quieres)
    public boolean validarCredenciales(String username, String password) {
        Optional<User> user = userRepository.findByUsername(username);
        if (user.isPresent()) {
            return passwordEncoder.matches(password, user.get().getPassword());
        }
        return false;
    }
}
