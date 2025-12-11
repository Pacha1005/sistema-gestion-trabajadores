package com.utp.tarea.validator;

import com.utp.tarea.model.Trabajador;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.ValidationUtils;
import org.springframework.validation.Validator;

import java.util.regex.Pattern;

@Component
public class TrabajadorValidator implements Validator {
    
    private static final Pattern EMAIL_PATTERN = 
        Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    
    private static final Pattern DNI_PATTERN = Pattern.compile("^\\d{8}$");
    
    @Override
    public boolean supports(Class<?> clazz) {
        return Trabajador.class.equals(clazz);
    }
    
    @Override
    public void validate(Object target, Errors errors) {
        Trabajador trabajador = (Trabajador) target;
        
        ValidationUtils.rejectIfEmptyOrWhitespace(errors, "nombre", 
            "campo.requerido", "El nombre es obligatorio");
        
        if (trabajador.getNombre() != null) {
            if (trabajador.getNombre().length() < 2) {
                errors.rejectValue("nombre", "campo.minimo", 
                    "El nombre debe tener al menos 2 caracteres");
            }
            if (trabajador.getNombre().length() > 100) {
                errors.rejectValue("nombre", "campo.maximo", 
                    "El nombre no puede exceder 100 caracteres");
            }
        }
        
        ValidationUtils.rejectIfEmptyOrWhitespace(errors, "dni", 
            "campo.requerido", "El DNI es obligatorio");
        
        if (trabajador.getDni() != null && !trabajador.getDni().isEmpty()) {
            if (!DNI_PATTERN.matcher(trabajador.getDni()).matches()) {
                errors.rejectValue("dni", "campo.formato", 
                    "El DNI debe tener exactamente 8 dígitos numéricos");
            }
        }
        
        ValidationUtils.rejectIfEmptyOrWhitespace(errors, "rol", 
            "campo.requerido", "El rol es obligatorio");
        
        if (trabajador.getRol() != null && trabajador.getRol().length() > 50) {
            errors.rejectValue("rol", "campo.maximo", 
                "El rol no puede exceder 50 caracteres");
        }
        
        ValidationUtils.rejectIfEmptyOrWhitespace(errors, "correo", 
            "campo.requerido", "El correo es obligatorio");
        
        if (trabajador.getCorreo() != null && !trabajador.getCorreo().isEmpty()) {
            if (!EMAIL_PATTERN.matcher(trabajador.getCorreo()).matches()) {
                errors.rejectValue("correo", "campo.formato", 
                    "Debe ser un correo electrónico válido");
            }
            if (trabajador.getCorreo().length() > 100) {
                errors.rejectValue("correo", "campo.maximo", 
                    "El correo no puede exceder 100 caracteres");
            }
        }
        
        if (trabajador.getObservacion() != null && trabajador.getObservacion().length() > 500) {
            errors.rejectValue("observacion", "campo.maximo", 
                "La observación no puede exceder 500 caracteres");
        }
    }
    
    public void validateBusinessRules(Trabajador trabajador, Errors errors) {
        if ("Supervisor".equalsIgnoreCase(trabajador.getRol()) || 
            "Gerente".equalsIgnoreCase(trabajador.getRol())) {
            if (trabajador.getObservacion() == null || trabajador.getObservacion().trim().isEmpty()) {
                errors.rejectValue("observacion", "campo.requerido.condicional", 
                    "Los supervisores y gerentes deben tener observaciones");
            }
        }
    }
}