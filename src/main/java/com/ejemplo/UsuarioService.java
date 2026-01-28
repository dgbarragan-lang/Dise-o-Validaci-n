package com.ejemplo;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio para gestionar usuarios en el sistema.
 * Proporciona operaciones CRUD y consultas sobre usuarios.
 */
public class UsuarioService {
    private Map<String, Usuario> usuarios = new HashMap<>();
    private int totalRegistros = 0;
    
    // ============ OPERACIONES CRUD ============
    
    /**
     * Registra un nuevo usuario en el sistema.
     * @param usuario Usuario a registrar
     * @return El usuario registrado
     * @throws IllegalArgumentException si el usuario es inválido
     */
    public Usuario registrarUsuario(Usuario usuario) {
        if (usuario == null) {
            throw new IllegalArgumentException("El usuario no puede ser nulo");
        }
        
        if (!usuario.esEmailValido()) {
            throw new IllegalArgumentException("El email del usuario es inválido: " + usuario.getEmail());
        }
        
        if (usuarios.containsKey(usuario.getId())) {
            throw new IllegalArgumentException("Ya existe un usuario con ID: " + usuario.getId());
        }
        
        if (existeEmail(usuario.getEmail())) {
            throw new IllegalArgumentException("Ya existe un usuario con email: " + usuario.getEmail());
        }
        
        usuarios.put(usuario.getId(), usuario);
        totalRegistros++;
        
        System.out.println("✅ Usuario registrado: " + usuario.getNombreCompleto());
        return usuario;
    }
    
    /**
     * Busca un usuario por su ID.
     * @param id ID del usuario a buscar
     * @return Usuario encontrado o null si no existe
     */
    public Usuario buscarUsuario(String id) {
        Usuario usuario = usuarios.get(id);
        if (usuario == null) {
            System.out.println("⚠️ Usuario con ID " + id + " no encontrado");
        }
        return usuario;
    }
    
    /**
     * Busca un usuario por su email.
     * @param email Email del usuario
     * @return Usuario encontrado o null
     */
    public Usuario buscarPorEmail(String email) {
        for (Usuario usuario : usuarios.values()) {
            if (usuario.getEmail().equalsIgnoreCase(email)) {
                return usuario;
            }
        }
        System.out.println("⚠️ Usuario con email " + email + " no encontrado");
        return null;
    }
    
    /**
     * Actualiza la información de un usuario.
     * @param id ID del usuario a actualizar
     * @param nuevoNombre Nuevo nombre (opcional, null para no cambiar)
     * @param nuevoEmail Nuevo email (opcional, null para no cambiar)
     * @return true si se actualizó correctamente
     */
    public boolean actualizarUsuario(String id, String nuevoNombre, String nuevoEmail) {
        Usuario usuario = usuarios.get(id);
        if (usuario == null) {
            System.out.println("❌ No se puede actualizar: usuario " + id + " no encontrado");
            return false;
        }
        
        try {
            if (nuevoNombre != null && !nuevoNombre.trim().isEmpty()) {
                usuario.setNombre(nuevoNombre);
            }
            
            if (nuevoEmail != null && !nuevoEmail.trim().isEmpty()) {
                if (existeEmail(nuevoEmail) && !usuario.getEmail().equalsIgnoreCase(nuevoEmail)) {
                    throw new IllegalArgumentException("El email " + nuevoEmail + " ya está en uso");
                }
                usuario.setEmail(nuevoEmail);
            }
            
            System.out.println("✅ Usuario " + id + " actualizado correctamente");
            return true;
            
        } catch (IllegalArgumentException e) {
            System.out.println("❌ Error al actualizar usuario " + id + ": " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Elimina un usuario del sistema.
     * @param id ID del usuario a eliminar
     * @return true si se eliminó correctamente
     */
    public boolean eliminarUsuario(String id) {
        Usuario eliminado = usuarios.remove(id);
        if (eliminado != null) {
            System.out.println("✅ Usuario " + id + " eliminado: " + eliminado.getNombreCompleto());
            return true;
        } else {
            System.out.println("⚠️ No se pudo eliminar: usuario " + id + " no encontrado");
            return false;
        }
    }
    
    // ============ CONSULTAS Y REPORTES ============
    
    /**
     * Obtiene todos los usuarios registrados.
     * @return Lista de todos los usuarios
     */
    public List<Usuario> obtenerTodosUsuarios() {
        return new ArrayList<>(usuarios.values());
    }
    
    /**
     * Obtiene usuarios activos.
     * @return Lista de usuarios activos
     */
    public List<Usuario> obtenerUsuariosActivos() {
        return usuarios.values().stream()
                .filter(Usuario::isActivo)
                .collect(Collectors.toList());
    }
    
    /**
     * Obtiene usuarios inactivos.
     * @return Lista de usuarios inactivos
     */
    public List<Usuario> obtenerUsuariosInactivos() {
        return usuarios.values().stream()
                .filter(u -> !u.isActivo())
                .collect(Collectors.toList());
    }
    
    /**
     * Obtiene usuarios mayores de edad.
     * @return Lista de usuarios mayores de 18 años
     */
    public List<Usuario> obtenerUsuariosMayoresDeEdad() {
        return usuarios.values().stream()
                .filter(Usuario::esMayorDeEdad)
                .collect(Collectors.toList());
    }
    
    /**
     * Busca usuarios por nombre (búsqueda parcial).
     * @param nombreBuscado Fragmento del nombre a buscar
     * @return Lista de usuarios cuyo nombre contiene el texto
     */
    public List<Usuario> buscarPorNombre(String nombreBuscado) {
        if (nombreBuscado == null || nombreBuscado.trim().isEmpty()) {
            return new ArrayList<>();
        }
        
        String busqueda = nombreBuscado.toLowerCase().trim();
        return usuarios.values().stream()
                .filter(u -> u.getNombre().toLowerCase().contains(busqueda) ||
                            u.getApellido().toLowerCase().contains(busqueda))
                .collect(Collectors.toList());
    }
    
    /**
     * Obtiene usuarios registrados en un rango de edades.
     * @param edadMin Edad mínima (inclusive)
     * @param edadMax Edad máxima (inclusive)
     * @return Lista de usuarios en el rango de edades
     */
    public List<Usuario> obtenerUsuariosPorRangoEdad(int edadMin, int edadMax) {
        return usuarios.values().stream()
                .filter(u -> {
                    int edad = u.calcularEdad();
                    return edad >= edadMin && edad <= edadMax;
                })
                .collect(Collectors.toList());
    }
    
    // ============ MÉTRICAS Y ESTADÍSTICAS ============
    
    /**
     * Cuenta el total de usuarios registrados.
     * @return Número total de usuarios
     */
    public int contarTotalUsuarios() {
        return usuarios.size();
    }
    
    /**
     * Cuenta usuarios activos.
     * @return Número de usuarios activos
     */
    public int contarUsuariosActivos() {
        return (int) usuarios.values().stream()
                .filter(Usuario::isActivo)
                .count();
    }
    
    /**
     * Cuenta usuarios inactivos.
     * @return Número de usuarios inactivos
     */
    public int contarUsuariosInactivos() {
        return contarTotalUsuarios() - contarUsuariosActivos();
    }
    
    /**
     * Calcula el promedio de edad de los usuarios.
     * @return Promedio de edad
     */
    public double calcularPromedioEdad() {
        if (usuarios.isEmpty()) {
            return 0.0;
        }
        
        double sumaEdades = usuarios.values().stream()
                .mapToInt(Usuario::calcularEdad)
                .sum();
        
        return sumaEdades / usuarios.size();
    }
    
    /**
     * Obtiene la edad del usuario más joven.
     * @return Edad del usuario más joven
     */
    public int obtenerEdadMinima() {
        return usuarios.values().stream()
                .mapToInt(Usuario::calcularEdad)
                .min()
                .orElse(0);
    }
    
    /**
     * Obtiene la edad del usuario más viejo.
     * @return Edad del usuario más viejo
     */
    public int obtenerEdadMaxima() {
        return usuarios.values().stream()
                .mapToInt(Usuario::calcularEdad)
                .max()
                .orElse(0);
    }
    
    // ============ VALIDACIONES Y UTILIDADES ============
    
    /**
     * Verifica si existe un usuario con el email dado.
     * @param email Email a verificar
     * @return true si existe un usuario con ese email
     */
    public boolean existeEmail(String email) {
        return usuarios.values().stream()
                .anyMatch(u -> u.getEmail().equalsIgnoreCase(email));
    }
    
    /**
     * Verifica si existe un usuario con el ID dado.
     * @param id ID a verificar
     * @return true si existe un usuario con ese ID
     */
    public boolean existeUsuario(String id) {
        return usuarios.containsKey(id);
    }
    
    /**
     * Intento de login para un usuario.
     * @param id ID del usuario
     * @param password Contraseña
     * @return true si el login es exitoso
     */
    public boolean loginUsuario(String id, String password) {
        Usuario usuario = usuarios.get(id);
        if (usuario == null) {
            System.out.println("❌ Login fallido: usuario " + id + " no existe");
            return false;
        }
        return usuario.login(password);
    }
    
    /**
     * Activa un usuario por ID.
     * @param id ID del usuario
     * @return true si se activó correctamente
     */
    public boolean activarUsuario(String id) {
        Usuario usuario = usuarios.get(id);
        if (usuario != null) {
            usuario.activar();
            return true;
        }
        return false;
    }
    
    /**
     * Desactiva un usuario por ID.
     * @param id ID del usuario
     * @return true si se desactivó correctamente
     */
    public boolean desactivarUsuario(String id) {
        Usuario usuario = usuarios.get(id);
        if (usuario != null) {
            usuario.desactivar();
            return true;
        }
        return false;
    }
    
    /**
     * Obtiene estadísticas generales del sistema.
     * @return String con estadísticas formateadas
     */
    public String obtenerEstadisticas() {
        return String.format(
            "📊 ESTADÍSTICAS DEL SISTEMA:\n" +
            "Total usuarios: %d\n" +
            "Usuarios activos: %d\n" +
            "Usuarios inactivos: %d\n" +
            "Promedio edad: %.1f años\n" +
            "Edad mínima: %d años\n" +
            "Edad máxima: %d años\n" +
            "Total registros realizados: %d",
            contarTotalUsuarios(),
            contarUsuariosActivos(),
            contarUsuariosInactivos(),
            calcularPromedioEdad(),
            obtenerEdadMinima(),
            obtenerEdadMaxima(),
            totalRegistros
        );
    }
    
    /**
     * Limpia todos los usuarios del sistema.
     * @return Número de usuarios eliminados
     */
    public int limpiarTodosUsuarios() {
        int cantidad = usuarios.size();
        usuarios.clear();
        System.out.println("🧹 Se eliminaron " + cantidad + " usuarios del sistema");
        return cantidad;
    }
}