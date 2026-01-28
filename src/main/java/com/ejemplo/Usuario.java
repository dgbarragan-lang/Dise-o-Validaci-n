package com.ejemplo;

import java.time.LocalDate;
import java.time.Period;

/**
 * Clase que representa a un usuario del sistema.
 * Contiene información personal y métodos para validación y gestión.
 */
public class Usuario {
    private String id;
    private String nombre;
    private String apellido;
    private String email;
    private LocalDate fechaNacimiento;
    private boolean activo;
    private int intentosLogin;
    
    /**
     * Constructor principal para crear un usuario.
     * @param id Identificador único del usuario
     * @param nombre Nombre del usuario
     * @param apellido Apellido del usuario
     * @param email Correo electrónico
     * @param fechaNacimiento Fecha de nacimiento
     */
    public Usuario(String id, String nombre, String apellido, String email, LocalDate fechaNacimiento) {
        setId(id);
        setNombre(nombre);
        setApellido(apellido);
        setEmail(email);
        setFechaNacimiento(fechaNacimiento);
        this.activo = true;
        this.intentosLogin = 0;
    }
    
    /**
     * Constructor simplificado para pruebas.
     * @param id Identificador único
     * @param nombre Nombre completo
     * @param email Correo electrónico
     */
    public Usuario(String id, String nombre, String email) {
        this(id, nombre, "", email, LocalDate.now().minusYears(20));
    }
    
    // ============ GETTERS ============
    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getEmail() { return email; }
    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public boolean isActivo() { return activo; }
    public int getIntentosLogin() { return intentosLogin; }
    
    // ============ SETTERS CON VALIDACIÓN ============
    public void setId(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("El ID no puede estar vacío");
        }
        this.id = id;
    }
    
    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        this.nombre = nombre.trim();
    }
    
    public void setApellido(String apellido) {
        this.apellido = apellido != null ? apellido.trim() : "";
    }
    
    public void setEmail(String email) {
        if (!esEmailValido(email)) {
            throw new IllegalArgumentException("Email inválido: " + email);
        }
        this.email = email;
    }
    
    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        if (fechaNacimiento == null) {
            throw new IllegalArgumentException("La fecha de nacimiento no puede ser nula");
        }
        if (fechaNacimiento.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha de nacimiento no puede ser futura");
        }
        this.fechaNacimiento = fechaNacimiento;
    }
    
    // ============ MÉTODOS DE NEGOCIO ============
    
    /**
     * Desactiva el usuario.
     */
    public void desactivar() {
        this.activo = false;
        System.out.println("Usuario " + id + " desactivado");
    }
    
    /**
     * Activa el usuario y reinicia intentos de login.
     */
    public void activar() {
        this.activo = true;
        this.intentosLogin = 0;
        System.out.println("Usuario " + id + " activado");
    }
    
    /**
     * Valida si un email es válido.
     * @param email Email a validar
     * @return true si el email es válido
     */
    public static boolean esEmailValido(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        return email.matches(emailRegex);
    }
    
    /**
     * Valida el email actual del usuario.
     * @return true si el email actual es válido
     */
    public boolean esEmailValido() {
        return esEmailValido(this.email);
    }
    
    /**
     * Calcula la edad del usuario en años.
     * @return Edad en años
     */
    public int calcularEdad() {
        if (fechaNacimiento == null) {
            return 0;
        }
        return Period.between(fechaNacimiento, LocalDate.now()).getYears();
    }
    
    /**
     * Verifica si el usuario es mayor de edad.
     * @return true si tiene 18 años o más
     */
    public boolean esMayorDeEdad() {
        return calcularEdad() >= 18;
    }
    
    /**
     * Intento de login del usuario.
     * @param password Contraseña a verificar
     * @return true si el login es exitoso
     */
    public boolean login(String password) {
        if (!activo) {
            System.out.println("Login fallido: usuario inactivo");
            return false;
        }
        
        // Simulación simple de validación de contraseña
        boolean loginExitoso = "password123".equals(password);
        
        if (loginExitoso) {
            intentosLogin = 0;
            System.out.println("Login exitoso para usuario " + id);
            return true;
        } else {
            intentosLogin++;
            System.out.println("Login fallido para usuario " + id + ". Intentos: " + intentosLogin);
            
            if (intentosLogin >= 3) {
                desactivar();
                System.out.println("Usuario " + id + " desactivado por demasiados intentos fallidos");
            }
            return false;
        }
    }
    
    /**
     * Obtiene el nombre completo del usuario.
     * @return Nombre y apellido concatenados
     */
    public String getNombreCompleto() {
        if (apellido == null || apellido.isEmpty()) {
            return nombre;
        }
        return nombre + " " + apellido;
    }
    
    /**
     * Obtiene las iniciales del usuario.
     * @return Iniciales (ej: "JP" para Juan Pérez)
     */
    public String getIniciales() {
        String iniciales = nombre.substring(0, 1).toUpperCase();
        if (apellido != null && !apellido.isEmpty()) {
            iniciales += apellido.substring(0, 1).toUpperCase();
        }
        return iniciales;
    }
    
    // ============ OVERRIDE METHODS ============
    
    @Override
    public String toString() {
        return String.format("Usuario[ID=%s, Nombre=%s, Email=%s, Activo=%s, Edad=%d]", 
                            id, getNombreCompleto(), email, activo, calcularEdad());
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Usuario usuario = (Usuario) obj;
        return id.equals(usuario.id);
    }
    
    @Override
    public int hashCode() {
        return id.hashCode();
    }
}