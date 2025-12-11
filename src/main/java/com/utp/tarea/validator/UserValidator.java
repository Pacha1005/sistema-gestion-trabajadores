package com.utp.tarea.validator;

import com.utp.tarea.model.User;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.ValidationUtils;
import org.springframework.validation.Validator;

import java.util.regex.Pattern;

@Component
public class UserValidator implements Validator {
    
    // Patrón para validar email
    private static final Pattern EMAIL_PATTERN = 
        Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    
    @Override
    public boolean supports(Class<?> clazz) {
        return User.class.equals(clazz);
    }
    
    @Override
    public void validate(Object target, Errors errors) {
        User user = (User) target;
        
        // Validar username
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
            // Validar que solo contenga letras, números y guiones bajos
            if (!user.getUsername().matches("^[a-zA-Z0-9_]+$")) {
                errors.rejectValue("username", "campo.formato", 
                    "El username solo puede contener letras, números y guiones bajos");
            }
        }
        
        // Validar password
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
        }
        
        // Validar email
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
        }
    }
    
    // Método adicional para validar fortaleza de contraseña
    public void validatePasswordStrength(User user, Errors errors) {
        if (user.getPassword() != null) {
            String password = user.getPassword();
            
            // Verificar que contenga al menos una letra mayúscula
            if (!password.matches(".*[A-Z].*")) {
                errors.rejectValue("password", "password.debil", 
                    "La contraseña debe contener al menos una letra mayúscula");
            }
            
            // Verificar que contenga al menos una letra minúscula
            if (!password.matches(".*[a-z].*")) {
                errors.rejectValue("password", "password.debil", 
                    "La contraseña debe contener al menos una letra minúscula");
            }
            
            // Verificar que contenga al menos un número
            if (!password.matches(".*\\d.*")) {
                errors.rejectValue("password", "password.debil", 
                    "La contraseña debe contener al menos un número");
            }
        }
    }
}