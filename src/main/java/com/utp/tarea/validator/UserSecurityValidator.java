package com.utp.tarea.validator;

import java.util.regex.Pattern;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.ValidationUtils;
import org.springframework.validation.Validator;

import com.utp.tarea.model.User;
import com.utp.tarea.repository.UserRepository;

@Component
public class UserSecurityValidator implements Validator {

    // Patrón para validar email
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    @Autowired
    private UserRepository userRepository;

    @Override
    public boolean supports(Class<?> clazz) {
        return User.class.equals(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {
        User user = (User) target;

        // USERNAME
        ValidationUtils.rejectIfEmptyOrWhitespace(errors, "username",
                "campo.requerido", "El nombre de usuario es obligatorio");

        if (user.getUsername() != null) {
            if (user.getUsername().length() < 4) {
                errors.rejectValue("username", "campo.minimo",
                        "El username debe tener al menos 4 caracteres");
            }
            if (user.getUsername().length() > 50) {
                errors.rejectValue("username", "campo.maximo",
                        "El username no puede exceder 50 caracteres");
            }
            if (!user.getUsername().matches("^[a-zA-Z0-9_]+$")) {
                errors.rejectValue("username", "campo.formato",
                        "El username solo puede contener letras, números y guiones bajos");
            }

            // Validar duplicados solo cuando es nuevo usuario
            if (user.getId() == null && userRepository.existsByUsername(user.getUsername())) {
                errors.rejectValue("username", "usuario.duplicado",
                        "El username ya está registrado");
            }
        }

        // PASSWORD
        ValidationUtils.rejectIfEmptyOrWhitespace(errors, "password",
                "campo.requerido", "La contraseña es obligatoria");

        if (user.getPassword() != null) {
            if (user.getPassword().length() < 6) {
                errors.rejectValue("password", "campo.minimo",
                        "La contraseña debe tener al menos 6 caracteres");
            }
            if (user.getPassword().length() > 100) {
                errors.rejectValue("password", "campo.maximo",
                        "La contraseña no puede exceder 100 caracteres");
            }
            validatePasswordStrength(user, errors);
        }

        // EMAIL
        ValidationUtils.rejectIfEmptyOrWhitespace(errors, "email",
                "campo.requerido", "El email es obligatorio");

        if (user.getEmail() != null && !user.getEmail().isEmpty()) {
            if (!EMAIL_PATTERN.matcher(user.getEmail()).matches()) {
                errors.rejectValue("email", "campo.formato",
                        "Debe ser un correo electrónico válido");
            }
            if (user.getEmail().length() > 100) {
                errors.rejectValue("email", "campo.maximo",
                        "El email no puede exceder 100 caracteres");
            }

            if (user.getId() == null && userRepository.existsByEmail(user.getEmail())) {
                errors.rejectValue("email", "email.duplicado",
                        "El email ya está registrado");
            }
        }
    }

    // Validar fortaleza de contraseña
    public void validatePasswordStrength(User user, Errors errors) {
        if (user.getPassword() != null) {
            String password = user.getPassword();

            if (!password.matches(".*[A-Z].*")) {
                errors.rejectValue("password", "password.debil",
                        "La contraseña debe contener al menos una letra mayúscula");
            }

            if (!password.matches(".*[a-z].*")) {
                errors.rejectValue("password", "password.debil",
                        "La contraseña debe contener al menos una letra minúscula");
            }

            if (!password.matches(".*\\d.*")) {
                errors.rejectValue("password", "password.debil",
                        "La contraseña debe contener al menos un número");
            }
        }
    }

    // Validar si el usuario está activo (por si lo usas en formularios)
    public void validateUserActive(User user, Errors errors) {
        if (!user.isActivo()) {
            errors.rejectValue("activo", "usuario.inactivo",
                    "El usuario está desactivado");
        }
    }
}
