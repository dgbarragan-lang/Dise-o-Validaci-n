package com.ejemplo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("👤 Pruebas de la Clase Usuario")
class UsuarioTest {
    
    private Usuario usuario;
    private final LocalDate fechaNacimiento = LocalDate.of(1995, 6, 15);
    
    @BeforeEach
    void setUp() {
        usuario = new Usuario("U001", "Ana", "García", "ana.garcia@email.com", fechaNacimiento);
        System.out.println("🔄 Preparando usuario para pruebas...");
    }
    
    @Nested
    @DisplayName("🏗️ Construcción y Validación")
    class Construccion {
        
        @Test
        @DisplayName("Creación exitosa de usuario")
        void testCreacionUsuario() {
            assertNotNull(usuario);
            assertEquals("U001", usuario.getId());
            assertEquals("Ana", usuario.getNombre());
            assertEquals("García", usuario.getApellido());
            assertEquals("ana.garcia@email.com", usuario.getEmail());
            assertTrue(usuario.isActivo());
            assertEquals(0, usuario.getIntentosLogin());
        }
        
        @Test
        @DisplayName("Constructor simplificado")
        void testConstructorSimplificado() {
            Usuario simple = new Usuario("U002", "Carlos", "carlos@test.com");
            
            assertNotNull(simple);
            assertEquals("U002", simple.getId());
            assertEquals("Carlos", simple.getNombre());
            assertEquals("carlos@test.com", simple.getEmail());
            assertTrue(simple.esMayorDeEdad());
        }
        
        @Test
        @DisplayName("Creación con ID nulo - lanza excepción")
        void testCreacionIdNulo() {
            assertThrows(IllegalArgumentException.class, 
                () -> new Usuario(null, "Nombre", "apellido", "email@test.com", fechaNacimiento));
        }
        
        @Test
        @DisplayName("Creación con nombre vacío - lanza excepción")
        void testCreacionNombreVacio() {
            assertThrows(IllegalArgumentException.class,
                () -> new Usuario("U003", "", "Apellido", "email@test.com", fechaNacimiento));
        }
        
        @Test
        @DisplayName("Creación con fecha futura - lanza excepción")
        void testCreacionFechaFutura() {
            LocalDate fechaFutura = LocalDate.now().plusDays(1);
            assertThrows(IllegalArgumentException.class,
                () -> new Usuario("U004", "Nombre", "Apellido", "email@test.com", fechaFutura));
        }
    }
    
    @Nested
    @DisplayName("📧 Validación de Email")
    class ValidacionEmail {
        
        @ParameterizedTest
        @ValueSource(strings = {
            "test@example.com",
            "user.name@domain.co",
            "user+tag@example.org",
            "USER@DOMAIN.COM"
        })
        @DisplayName("Emails válidos")
        void testEmailsValidos(String email) {
            assertTrue(Usuario.esEmailValido(email));
        }
        
        @ParameterizedTest
        @NullAndEmptySource
        @ValueSource(strings = {
            "invalid-email",
            "missing@domain",
            "@domain.com",
            "user@.com",
            "user@domain.",
            "user name@domain.com",
            "user@domain.c"
        })
        @DisplayName("Emails inválidos")
        void testEmailsInvalidos(String email) {
            assertFalse(Usuario.esEmailValido(email));
        }
        
        @Test
        @DisplayName("Actualizar email válido")
        void testActualizarEmailValido() {
            usuario.setEmail("nuevo.email@empresa.com");
            assertEquals("nuevo.email@empresa.com", usuario.getEmail());
        }
        
        @Test
        @DisplayName("Actualizar email inválido - lanza excepción")
        void testActualizarEmailInvalido() {
            assertThrows(IllegalArgumentException.class,
                () -> usuario.setEmail("email-invalido"));
        }
    }
    
    @Nested
    @DisplayName("🔐 Gestión de Estado y Autenticación")
    class GestionEstado {
        
        @Test
        @DisplayName("Desactivar usuario")
        void testDesactivarUsuario() {
            usuario.desactivar();
            assertFalse(usuario.isActivo());
        }
        
        @Test
        @DisplayName("Activar usuario")
        void testActivarUsuario() {
            usuario.desactivar();
            usuario.activar();
            assertTrue(usuario.isActivo());
            assertEquals(0, usuario.getIntentosLogin());
        }
        
        @Test
        @DisplayName("Login exitoso")
        void testLoginExitoso() {
            assertTrue(usuario.login("password123"));
            assertEquals(0, usuario.getIntentosLogin());
        }
        
        @Test
        @DisplayName("Login fallido incrementa intentos")
        void testLoginFallido() {
            assertFalse(usuario.login("contraseña-incorrecta"));
            assertEquals(1, usuario.getIntentosLogin());
        }
        
        @Test
        @DisplayName("Tres logins fallidos desactivan usuario")
        void testTresLoginsFallidos() {
            // Primer intento fallido
            assertFalse(usuario.login("wrong1"));
            assertEquals(1, usuario.getIntentosLogin());
            assertTrue(usuario.isActivo());
            
            // Segundo intento fallido
            assertFalse(usuario.login("wrong2"));
            assertEquals(2, usuario.getIntentosLogin());
            assertTrue(usuario.isActivo());
            
            // Tercer intento fallido - debe desactivar
            assertFalse(usuario.login("wrong3"));
            assertFalse(usuario.isActivo());
        }
        
        @Test
        @DisplayName("Login con usuario inactivo falla")
        void testLoginUsuarioInactivo() {
            usuario.desactivar();
            assertFalse(usuario.login("password123"));
        }
    }
    
    @Nested
    @DisplayName("📊 Cálculos y Métricas")
    class Calculos {
        
        @Test
        @DisplayName("Cálculo de edad correcto")
        void testCalcularEdad() {
            LocalDate fechaNac = LocalDate.now().minusYears(25).minusMonths(3);
            Usuario usuarioJoven = new Usuario("U005", "Joven", "Test", "test@email.com", fechaNac);
            
            assertEquals(25, usuarioJoven.calcularEdad());
        }
        
        @Test
        @DisplayName("Verificación mayor de edad")
        void testEsMayorDeEdad() {
            // Usuario de 28 años (debería ser mayor)
            assertTrue(usuario.esMayorDeEdad());
            
            // Usuario menor de edad
            LocalDate fechaMenor = LocalDate.now().minusYears(16);
            Usuario menor = new Usuario("U006", "Menor", "Test", "menor@test.com", fechaMenor);
            assertFalse(menor.esMayorDeEdad());
        }
        
        @Test
        @DisplayName("Obtener nombre completo")
        void testGetNombreCompleto() {
            assertEquals("Ana García", usuario.getNombreCompleto());
        }
        
        @Test
        @DisplayName("Obtener iniciales")
        void testGetIniciales() {
            assertEquals("AG", usuario.getIniciales());
        }
        
        @Test
        @DisplayName("Iniciales sin apellido")
        void testGetInicialesSinApellido() {
            Usuario sinApellido = new Usuario("U007", "María", "", "maria@test.com", fechaNacimiento);
            assertEquals("M", sinApellido.getIniciales());
        }
    }
    
    @Nested
    @DisplayName("🔄 Métodos equals, hashCode y toString")
    class MetodosObject {
        
        @Test
        @DisplayName("Equals con mismo ID")
        void testEqualsMismoId() {
            Usuario otroUsuario = new Usuario("U001", "Diferente", "Nombre", "otro@email.com", fechaNacimiento);
            assertEquals(usuario, otroUsuario);
        }
        
        @Test
        @DisplayName("Equals con diferente ID")
        void testEqualsDiferenteId() {
            Usuario diferente = new Usuario("U999", "Ana", "García", "ana@email.com", fechaNacimiento);
            assertNotEquals(usuario, diferente);
        }
        
        @Test
        @DisplayName("HashCode consistente con equals")
        void testHashCode() {
            Usuario mismoId = new Usuario("U001", "Otro", "Nombre", "email@otro.com", fechaNacimiento);
            assertEquals(usuario.hashCode(), mismoId.hashCode());
        }
        
        @Test
        @DisplayName("ToString contiene información relevante")
        void testToString() {
            String str = usuario.toString();
            assertTrue(str.contains("U001"));
            assertTrue(str.contains("Ana García"));
            assertTrue(str.contains("ana.garcia@email.com"));
        }
    }
}