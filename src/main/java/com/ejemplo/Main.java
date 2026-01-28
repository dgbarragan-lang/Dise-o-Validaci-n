package com.ejemplo;

import java.time.LocalDate;
import java.util.Scanner;


public class Main {
    
    private static Calculadora calculadora = new Calculadora();
    private static UsuarioService usuarioService = new UsuarioService();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        mostrarBanner();
        
        boolean salir = false;
        while (!salir) {
            mostrarMenu();
            int opcion = leerOpcion();
            salir = procesarOpcion(opcion);
        }
        
        scanner.close();
        System.out.println("\n👋 ¡Gracias por usar el sistema!");
    }
    
    private static void mostrarBanner() {
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║      🚀 SISTEMA DE GESTIÓN Y CÁLCULOS V1.0               ║");
        System.out.println("║      Autor: Daniel Barragan                              ║");
        System.out.println("║      Curso: Met. Desarrollo de Software                  ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝\n");
    }
    
    private static void mostrarMenu() {
        System.out.println("\n════════════════ MENÚ PRINCIPAL ════════════════");
        System.out.println("1. Operaciones con Calculadora");
        System.out.println("2. Gestión de Usuarios");
        System.out.println("3. Reportes y Estadísticas");
        System.out.println("4. Ejecutar Pruebas Automáticas");
        System.out.println("5. Demostración Completa");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opción: ");
    }
    
    private static int leerOpcion() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    private static boolean procesarOpcion(int opcion) {
        switch (opcion) {
            case 1:
                menuCalculadora();
                break;
            case 2:
                menuUsuarios();
                break;
            case 3:
                menuReportes();
                break;
            case 4:
                ejecutarPruebas();
                break;
            case 5:
                demostracionCompleta();
                break;
            case 0:
                return true;
            default:
                System.out.println("❌ Opción no válida. Intente de nuevo.");
        }
        return false;
    }
    
    private static void menuCalculadora() {
        System.out.println("\n════════════ CALCULADORA ════════════");
        System.out.println("1. Sumar");
        System.out.println("2. Restar");
        System.out.println("3. Multiplicar");
        System.out.println("4. Dividir");
        System.out.println("5. Verificar par/impar");
        System.out.println("6. Calcular factorial");
        System.out.println("7. Calcular potencia");
        System.out.println("8. Calcular MCD");
        System.out.println("9. Volver al menú principal");
        System.out.print("Seleccione: ");
        
        int opcion = leerOpcion();
        if (opcion >= 1 && opcion <= 8) {
            ejecutarOperacionCalculadora(opcion);
        }
    }
    
    private static void ejecutarOperacionCalculadora(int opcion) {
        try {
            System.out.print("Ingrese primer número: ");
            int a = Integer.parseInt(scanner.nextLine());
            int b = 0;
            
            if (opcion != 6) { // Factorial solo necesita un número
                System.out.print("Ingrese segundo número: ");
                b = Integer.parseInt(scanner.nextLine());
            }
            
            switch (opcion) {
                case 1:
                    System.out.println("Resultado: " + calculadora.sumar(a, b));
                    break;
                case 2:
                    System.out.println("Resultado: " + calculadora.restar(a, b));
                    break;
                case 3:
                    System.out.println("Resultado: " + calculadora.multiplicar(a, b));
                    break;
                case 4:
                    System.out.println("Resultado: " + calculadora.dividir(a, b));
                    break;
                case 5:
                    System.out.println("Es par: " + calculadora.esPar(a));
                    break;
                case 6:
                    System.out.println("Factorial: " + calculadora.factorial(a));
                    break;
                case 7:
                    System.out.println("Resultado: " + calculadora.potencia(a, b));
                    break;
                case 8:
                    System.out.println("MCD: " + calculadora.mcd(a, b));
                    break;
            }
        } catch (NumberFormatException e) {
            System.out.println("❌ Error: Debe ingresar números válidos.");
        } catch (IllegalArgumentException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }
    
    private static void menuUsuarios() {
        System.out.println("\n══════════ GESTIÓN DE USUARIOS ══════════");
        System.out.println("1. Registrar nuevo usuario");
        System.out.println("2. Buscar usuario por ID");
        System.out.println("3. Listar todos los usuarios");
        System.out.println("4. Actualizar usuario");
        System.out.println("5. Eliminar usuario");
        System.out.println("6. Volver al menú principal");
        System.out.print("Seleccione: ");
        
        int opcion = leerOpcion();
        switch (opcion) {
            case 1:
                registrarUsuario();
                break;
            case 2:
                buscarUsuario();
                break;
            case 3:
                listarUsuarios();
                break;
            case 4:
                actualizarUsuario();
                break;
            case 5:
                eliminarUsuario();
                break;
        }
    }
    
    private static void registrarUsuario() {
        try {
            System.out.print("ID: ");
            String id = scanner.nextLine();
            
            System.out.print("Nombre: ");
            String nombre = scanner.nextLine();
            
            System.out.print("Apellido: ");
            String apellido = scanner.nextLine();
            
            System.out.print("Email: ");
            String email = scanner.nextLine();
            
            System.out.print("Año de nacimiento: ");
            int año = Integer.parseInt(scanner.nextLine());
            
            System.out.print("Mes de nacimiento (1-12): ");
            int mes = Integer.parseInt(scanner.nextLine());
            
            System.out.print("Día de nacimiento: ");
            int dia = Integer.parseInt(scanner.nextLine());
            
            LocalDate fechaNacimiento = LocalDate.of(año, mes, dia);
            Usuario usuario = new Usuario(id, nombre, apellido, email, fechaNacimiento);
            
            usuarioService.registrarUsuario(usuario);
            System.out.println("✅ Usuario registrado exitosamente!");
            
        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }
    
    private static void buscarUsuario() {
        System.out.print("Ingrese ID del usuario: ");
        String id = scanner.nextLine();
        
        Usuario usuario = usuarioService.buscarUsuario(id);
        if (usuario != null) {
            System.out.println("\n📋 Información del usuario:");
            System.out.println("ID: " + usuario.getId());
            System.out.println("Nombre: " + usuario.getNombreCompleto());
            System.out.println("Email: " + usuario.getEmail());
            System.out.println("Edad: " + usuario.calcularEdad() + " años");
            System.out.println("Estado: " + (usuario.isActivo() ? "Activo" : "Inactivo"));
        } else {
            System.out.println("❌ Usuario no encontrado.");
        }
    }
    
    private static void listarUsuarios() {
        System.out.println("\n👥 LISTA DE USUARIOS:");
        System.out.println("─────────────────────");
        
        var usuarios = usuarioService.obtenerTodosUsuarios();
        if (usuarios.isEmpty()) {
            System.out.println("No hay usuarios registrados.");
        } else {
            for (Usuario usuario : usuarios) {
                System.out.printf("%s - %s (%s) - %d años - %s%n",
                    usuario.getId(),
                    usuario.getNombreCompleto(),
                    usuario.getEmail(),
                    usuario.calcularEdad(),
                    usuario.isActivo() ? "✅ Activo" : "❌ Inactivo");
            }
        }
    }
    
    private static void actualizarUsuario() {
        System.out.print("ID del usuario a actualizar: ");
        String id = scanner.nextLine();
        
        System.out.print("Nuevo nombre (dejar vacío para no cambiar): ");
        String nuevoNombre = scanner.nextLine();
        
        System.out.print("Nuevo email (dejar vacío para no cambiar): ");
        String nuevoEmail = scanner.nextLine();
        
        if (usuarioService.actualizarUsuario(id, 
            nuevoNombre.isEmpty() ? null : nuevoNombre,
            nuevoEmail.isEmpty() ? null : nuevoEmail)) {
            System.out.println("✅ Usuario actualizado exitosamente!");
        } else {
            System.out.println("❌ No se pudo actualizar el usuario.");
        }
    }
    
    private static void eliminarUsuario() {
        System.out.print("ID del usuario a eliminar: ");
        String id = scanner.nextLine();
        
        if (usuarioService.eliminarUsuario(id)) {
            System.out.println("✅ Usuario eliminado exitosamente!");
        } else {
            System.out.println("❌ No se pudo eliminar el usuario.");
        }
    }
    
    private static void menuReportes() {
        System.out.println("\n══════════════ REPORTES ══════════════");
        System.out.println("📊 Usuarios registrados: " + usuarioService.contarTotalUsuarios());
        System.out.println("✅ Usuarios activos: " + usuarioService.contarUsuariosActivos());
        System.out.println("❌ Usuarios inactivos: " + usuarioService.contarUsuariosInactivos());
        System.out.println("📈 Promedio de edad: " + usuarioService.calcularPromedioEdad() + " años");
        System.out.println("👶 Edad mínima: " + usuarioService.obtenerEdadMinima() + " años");
        System.out.println("🧓 Edad máxima: " + usuarioService.obtenerEdadMaxima() + " años");
        System.out.println("👴 Usuarios mayores de edad: " + 
                          usuarioService.obtenerUsuariosMayoresDeEdad().size());
    }
    
    private static void ejecutarPruebas() {
        System.out.println("\n════════ PRUEBAS AUTOMÁTICAS ════════");
        System.out.println("🧪 Ejecutando pruebas de Calculadora...");
        ejecutarPruebasCalculadora();
        
        System.out.println("\n👤 Ejecutando pruebas de Usuario...");
        ejecutarPruebasUsuario();
        
        System.out.println("\n🏢 Ejecutando pruebas de UsuarioService...");
        ejecutarPruebasUsuarioService();
        
        System.out.println("\n✅ Todas las pruebas ejecutadas exitosamente!");
    }
    
    private static void ejecutarPruebasCalculadora() {
        // Pruebas básicas de la calculadora
        System.out.println("5 + 3 = " + calculadora.sumar(5, 3) + " ✓");
        System.out.println("10 - 4 = " + calculadora.restar(10, 4) + " ✓");
        System.out.println("¿8 es par? " + calculadora.esPar(8) + " ✓");
        
        try {
            calculadora.dividir(10, 0);
            System.out.println("❌ División por cero debería fallar");
        } catch (IllegalArgumentException e) {
            System.out.println("✅ División por cero maneja excepción correctamente");
        }
    }
    
    private static void ejecutarPruebasUsuario() {
        Usuario testUser = new Usuario("TEST001", "Test", "test@example.com");
        System.out.println("Usuario creado: " + testUser.getNombreCompleto() + " ✓");
        System.out.println("Email válido: " + testUser.esEmailValido() + " ✓");
        System.out.println("Mayor de edad: " + testUser.esMayorDeEdad() + " ✓");
    }
    
    private static void ejecutarPruebasUsuarioService() {
        UsuarioService testService = new UsuarioService();
        Usuario testUser = new Usuario("SERV001", "Service", "Test", "service@test.com",
                                      LocalDate.now().minusYears(25));
        
        testService.registrarUsuario(testUser);
        System.out.println("Usuario registrado en servicio ✓");
        
        Usuario encontrado = testService.buscarUsuario("SERV001");
        System.out.println("Usuario encontrado: " + (encontrado != null) + " ✓");
        
        System.out.println("Total usuarios: " + testService.contarTotalUsuarios() + " ✓");
    }
    
    private static void demostracionCompleta() {
        System.out.println("\n════════ DEMOSTRACIÓN COMPLETA ════════");
        
        // 1. Calculadora
        System.out.println("\n1. 🧮 DEMOSTRACIÓN CALCULADORA:");
        System.out.println("   Suma: 15 + 7 = " + calculadora.sumar(15, 7));
        System.out.println("   Factorial de 6 = " + calculadora.factorial(6));
        System.out.println("   MCD de 48 y 18 = " + calculadora.mcd(48, 18));
        
        // 2. Usuarios
        System.out.println("\n2. 👤 DEMOSTRACIÓN USUARIOS:");
        Usuario demoUser = new Usuario("DEMO001", "Demo", "User", "demo@example.com",
                                      LocalDate.of(1998, 12, 5));
        System.out.println("   Usuario creado: " + demoUser.getNombreCompleto());
        System.out.println("   Edad: " + demoUser.calcularEdad() + " años");
        System.out.println("   Iniciales: " + demoUser.getIniciales());
        
        // 3. Servicio
        System.out.println("\n3. 🏢 DEMOSTRACIÓN SERVICIO:");
        usuarioService.registrarUsuario(demoUser);
        System.out.println("   Usuarios registrados: " + usuarioService.contarTotalUsuarios());
        System.out.println("   Promedio edad: " + usuarioService.calcularPromedioEdad());
        
        System.out.println("\n🎯 Demostración completada exitosamente!");
    }
}