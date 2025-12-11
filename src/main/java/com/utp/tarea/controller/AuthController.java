package com.utp.tarea.controller;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.utp.tarea.model.Role;
import com.utp.tarea.model.User;
import com.utp.tarea.security.JwtUtil;
import com.utp.tarea.service.UserService;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // =======================
    //        LOGIN
    // =======================
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> cred) {

        String username = cred.get("username");
        String password = cred.get("password");

        Optional<User> userOpt = userService.obtenerPorUsername(username);

        if (userOpt.isEmpty()) {
            return ResponseEntity.status(401).body(Map.of("mensaje", "Usuario o contraseña incorrectos"));
        }

        User user = userOpt.get();

        if (!passwordEncoder.matches(password, user.getPassword())) {
            return ResponseEntity.status(401).body(Map.of("mensaje", "Usuario o contraseña incorrectos"));
        }

        // Obtener roles como lista de String
        List<String> roles = user.getRoles()
                .stream()
                .map(Role::getNombre)
                .toList();

        // Generar token con roles
        String token = jwtUtil.generarToken(username, roles);

        return ResponseEntity.ok(Map.of(
                "token", token,
                "username", username,
                "roles", roles
        ));
    }
}
