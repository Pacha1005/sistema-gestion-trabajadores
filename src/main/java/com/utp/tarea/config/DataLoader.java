package com.utp.tarea.config;

import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.utp.tarea.model.Role;
import com.utp.tarea.model.User;
import com.utp.tarea.repository.RoleRepository;
import com.utp.tarea.repository.UserRepository;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private RoleRepository roleRepo;

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {

        if (!roleRepo.existsByNombre("ADMIN")) {
            roleRepo.save(new Role("ADMIN"));
        }
        if (!roleRepo.existsByNombre("USER")) {
            roleRepo.save(new Role("USER"));
        }

        if (!userRepo.existsByUsername("admin")) {

            User admin = new User(
                    "admin",
                    passwordEncoder.encode("admin123"),
                    "admin@correo.com"
            );

            admin.setRoles(Set.of(roleRepo.findByNombre("ADMIN").get()));
            userRepo.save(admin);

            System.out.println("✔ Usuario ADMIN creado: admin / admin123");
        }
    }
}
