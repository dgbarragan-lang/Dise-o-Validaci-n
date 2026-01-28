package com.ejemplo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Nested;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("🏢 Pruebas del Servicio de Usuarios")
class UsuarioServiceTest {
    
    private UsuarioService usuarioService;
    private Usuario usuario1;
    private Usuario usuario2;
    private Usuario usuario3;
    
    @BeforeEach
    void setUp() {
        usuarioService = new UsuarioService();
        
        usuario1 = new Usuario("001", "Ana", "García", "ana@empresa.com", 
                              LocalDate.of(1990, 5, 15));
        
        usuario2 = new Usuario("002", "Carlos", "López", "carlos@negocio.com", 
                              LocalDate.of(2005, 8, 20));
        
        usuario3 = new Usuario("003", "María", "Rodríguez", "maria@correo.com", 
                              LocalDate.of(1985, 3, 10));
        
        System.out.println("🔄 Preparando servicio de usuarios para pruebas...");
    }
    
    @Nested
    @DisplayName("📝 Operaciones CRUD")
    class OperacionesCRUD {
        
        @Test
        @DisplayName("Registrar usuario exitosamente")
        void testRegistrarUsuarioExitoso() {
            Usuario registrado = usuarioService.registrarUsuario(usuario1);
            
            assertNotNull(registrado);
            assertEquals(usuario1, registrado);
            assertEquals(1, usuarioService.contarTotalUsuarios());
            assertTrue(usuarioService.existeUsuario("001"));
        }
        
        @Test
        @DisplayName("Registrar usuario duplicado - lanza excepción")
        void testRegistrarUsuarioDuplicado() {
            usuarioService.registrarUsuario(usuario1);
            
            assertThrows(IllegalArgumentException.class,
                () -> usuarioService.registrarUsuario(usuario1));
        }
        
        @Test
        @DisplayName("Registrar usuario con email duplicado - lanza excepción")
        void testRegistrarUsuarioEmailDuplicado() {
            usuarioService.registrarUsuario(usuario1);
            
            Usuario duplicadoEmail = new Usuario("999", "Otro", "Usuario", 
                                                "ana@empresa.com", LocalDate.now().minusYears(25));
            
            assertThrows(IllegalArgumentException.class,
                () -> usuarioService.registrarUsuario(duplicadoEmail));
        }
        
        @Test
        @DisplayName("Buscar usuario existente")
        void testBuscarUsuarioExistente() {
            usuarioService.registrarUsuario(usuario1);
            Usuario encontrado = usuarioService.buscarUsuario("001");
            
            assertNotNull(encontrado);
            assertEquals(usuario1, encontrado);
        }
        
        @Test
        @DisplayName("Buscar usuario no existente")
        void testBuscarUsuarioNoExistente() {
            Usuario encontrado = usuarioService.buscarUsuario("999");
            assertNull(encontrado);
        }
        
        @Test
        @DisplayName("Actualizar usuario exitosamente")
        void testActualizarUsuario() {
            usuarioService.registrarUsuario(usuario1);
            
            boolean actualizado = usuarioService.actualizarUsuario("001", "Ana María", "ana.nueva@empresa.com");
            
            assertTrue(actualizado);
            Usuario actualizadoObj = usuarioService.buscarUsuario("001");
            assertEquals("Ana María", actualizadoObj.getNombre());
            assertEquals("ana.nueva@empresa.com", actualizadoObj.getEmail());
        }
        
        @Test
        @DisplayName("Actualizar usuario con email existente - falla")
        void testActualizarUsuarioEmailExistente() {
            usuarioService.registrarUsuario(usuario1);
            usuarioService.registrarUsuario(usuario2);
            
            boolean actualizado = usuarioService.actualizarUsuario("001", null, "carlos@negocio.com");
            
            assertFalse(actualizado);
        }
        
        @Test
        @DisplayName("Eliminar usuario existente")
        void testEliminarUsuarioExistente() {
            usuarioService.registrarUsuario(usuario1);
            
            boolean eliminado = usuarioService.eliminarUsuario("001");
            
            assertTrue(eliminado);
            assertFalse(usuarioService.existeUsuario("001"));
            assertEquals(0, usuarioService.contarTotalUsuarios());
        }
        
        @Test
        @DisplayName("Eliminar usuario no existente")
        void testEliminarUsuarioNoExistente() {
            boolean eliminado = usuarioService.eliminarUsuario("999");
            assertFalse(eliminado);
        }
    }
    
    @Nested
    @DisplayName("🔍 Consultas y Búsquedas")
    class Consultas {
        
        @BeforeEach
        void setUpConsultas() {
            usuarioService.registrarUsuario(usuario1);
            usuarioService.registrarUsuario(usuario2);
            usuarioService.registrarUsuario(usuario3);
        }
        
        @Test
        @DisplayName("Obtener todos los usuarios")
        void testObtenerTodosUsuarios() {
            assertEquals(3, usuarioService.obtenerTodosUsuarios().size());
        }
        
        @Test
        @DisplayName("Buscar por nombre parcial")
        void testBuscarPorNombre() {
            assertEquals(1, usuarioService.buscarPorNombre("Ana").size());
            assertEquals(1, usuarioService.buscarPorNombre("Carlos").size());
            assertEquals(1, usuarioService.buscarPorNombre("María").size());
            assertEquals(0, usuarioService.buscarPorNombre("Pedro").size());
        }
        
        @Test
        @DisplayName("Buscar por email")
        void testBuscarPorEmail() {
            Usuario encontrado = usuarioService.buscarPorEmail("ana@empresa.com");
            assertNotNull(encontrado);
            assertEquals(usuario1, encontrado);
        }
        
        @Test
        @DisplayName("Obtener usuarios activos")
        void testObtenerUsuariosActivos() {
            usuarioService.desactivarUsuario("002"); // Desactivar a Carlos
            assertEquals(2, usuarioService.obtenerUsuariosActivos().size());
        }
        
        @Test
        @DisplayName("Obtener usuarios mayores de edad")
        void testObtenerUsuariosMayoresDeEdad() {
            // Ana: 33 años, Carlos: 18 años, María: 38 años
            // Suponiendo que el año actual hace que Carlos tenga 18+
            assertEquals(3, usuarioService.obtenerUsuariosMayoresDeEdad().size());
        }
        
        @Test
        @DisplayName("Obtener usuarios por rango de edad")
        void testObtenerUsuariosPorRangoEdad() {
            // Buscar usuarios entre 30 y 40 años
            assertEquals(2, usuarioService.obtenerUsuariosPorRangoEdad(30, 40).size());
        }
    }
    
    @Nested
    @DisplayName("📊 Métricas y Estadísticas")
    class Metricas {
        
        @BeforeEach
        void setUpMetricas() {
            usuarioService.registrarUsuario(usuario1);
            usuarioService.registrarUsuario(usuario2);
            usuarioService.registrarUsuario(usuario3);
        }
        
        @Test
        @DisplayName("Contar total de usuarios")
        void testContarTotalUsuarios() {
            assertEquals(3, usuarioService.contarTotalUsuarios());
        }
        
        @Test
        @DisplayName("Contar usuarios activos")
        void testContarUsuariosActivos() {
            assertEquals(3, usuarioService.contarUsuariosActivos());
            
            usuarioService.desactivarUsuario("001");
            assertEquals(2, usuarioService.contarUsuariosActivos());
        }
        
        @Test
        @DisplayName("Calcular promedio de edad")
        void testCalcularPromedioEdad() {
            double promedio = usuarioService.calcularPromedioEdad();
            assertTrue(promedio > 0);
            System.out.println("📈 Promedio de edad: " + promedio);
        }
        
        @Test
        @DisplayName("Obtener edad mínima y máxima")
        void testEdadMinimaMaxima() {
            int minima = usuarioService.obtenerEdadMinima();
            int maxima = usuarioService.obtenerEdadMaxima();
            
            assertTrue(minima > 0);
            assertTrue(maxima >= minima);
            System.out.println("🎯 Edad mínima: " + minima + ", máxima: " + maxima);
        }
        
        @Test
        @DisplayName("Obtener estadísticas")
        void testObtenerEstadisticas() {
            String estadisticas = usuarioService.obtenerEstadisticas();
            assertNotNull(estadisticas);
            assertTrue(estadisticas.contains("Total usuarios"));
            System.out.println("📋 Estadísticas:\n" + estadisticas);
        }
    }
    
    @Nested
    @DisplayName("🔐 Autenticación y Gestión de Estado")
    class Autenticacion {
        
        @Test
        @DisplayName("Login exitoso")
        void testLoginExitoso() {
            usuarioService.registrarUsuario(usuario1);
            
            assertTrue(usuarioService.loginUsuario("001", "password123"));
        }
        
        @Test
        @DisplayName("Login fallido")
        void testLoginFallido() {
            usuarioService.registrarUsuario(usuario1);
            
            assertFalse(usuarioService.loginUsuario("001", "contraseña-incorrecta"));
        }
        
        @Test
        @DisplayName("Activar y desactivar usuarios")
        void testActivarDesactivar() {
            usuarioService.registrarUsuario(usuario1);
            
            assertTrue(usuarioService.desactivarUsuario("001"));
            assertFalse(usuario1.isActivo());
            
            assertTrue(usuarioService.activarUsuario("001"));
            assertTrue(usuario1.isActivo());
        }
    }
    
    @Test
    @DisplayName("🧹 Limpiar todos los usuarios")
    void testLimpiarTodosUsuarios() {
        usuarioService.registrarUsuario(usuario1);
        usuarioService.registrarUsuario(usuario2);
        
        assertEquals(2, usuarioService.contarTotalUsuarios());
        
        int eliminados = usuarioService.limpiarTodosUsuarios();
        
        assertEquals(2, eliminados);
        assertEquals(0, usuarioService.contarTotalUsuarios());
    }
}