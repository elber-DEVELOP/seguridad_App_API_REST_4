package com.seguridad.app.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.Connection;

@Component
public class StartupLogger {

    @Autowired
    private Environment environment;

    @Autowired
    private DataSource dataSource;

    @EventListener(ApplicationReadyEvent.class)
    public void onApplicationReady() {
        String port = environment.getProperty("server.port", "8080");
        String contextPath = environment.getProperty("server.servlet.context-path", "");
        
        System.out.println("\n" + "=".repeat(80));
        System.out.println("🚀 APLICACIÓN INICIADA CORRECTAMENTE");
        System.out.println("=".repeat(80));
        
        // Información del servidor
        System.out.println("\n📡 INFORMACIÓN DEL SERVIDOR:");
        System.out.println("   ➤ URL de acceso: http://localhost:" + port + contextPath);
        System.out.println("   ➤ Puerto: " + port);
        System.out.println("   ➤ Perfil activo: " + 
            String.join(", ", environment.getActiveProfiles().length > 0 
                ? environment.getActiveProfiles() 
                : new String[]{"default"}));
        
        // Información de la base de datos
        System.out.println("\n💾 INFORMACIÓN DE BASE DE DATOS:");
        try (Connection connection = dataSource.getConnection()) {
            String dbUrl = connection.getMetaData().getURL();
            String dbUser = connection.getMetaData().getUserName();
            String dbProduct = connection.getMetaData().getDatabaseProductName();
            String dbVersion = connection.getMetaData().getDatabaseProductVersion();
            
            System.out.println("   ➤ Estado: ✅ CONECTADO");
            System.out.println("   ➤ Base de datos: " + dbProduct + " " + dbVersion);
            System.out.println("   ➤ URL: " + dbUrl);
            System.out.println("   ➤ Usuario: " + dbUser);
        } catch (Exception e) {
            System.out.println("   ➤ Estado: ❌ ERROR DE CONEXIÓN");
            System.out.println("   ➤ Error: " + e.getMessage());
        }
        
        // Endpoints disponibles
        System.out.println("\n🔐 ENDPOINTS DE AUTENTICACIÓN:");
        System.out.println("   ➤ Login: http://localhost:" + port + "/login");
        System.out.println("   ➤ Home: http://localhost:" + port + "/home");
        System.out.println("   ➤ Logout: POST http://localhost:" + port + "/logout");
        
        System.out.println("\n👥 ENDPOINTS DE EMPLEADOS (WEB):");
        System.out.println("   ➤ Gestión: http://localhost:" + port + "/empleados");
        
        System.out.println("\n🌐 ENDPOINTS API REST:");
        System.out.println("   ➤ GET    /api/empleados          - Listar todos (público)");
        System.out.println("   ➤ GET    /api/empleados/{id}     - Consultar por ID (público)");
        System.out.println("   ➤ POST   /api/empleados          - Crear (ADMIN/USER)");
        System.out.println("   ➤ PUT    /api/empleados/{id}     - Actualizar (ADMIN/USER)");
        System.out.println("   ➤ DELETE /api/empleados/{id}     - Eliminar (ADMIN)");
        
        System.out.println("\n👤 USUARIOS DE PRUEBA:");
        System.out.println("   ➤ ADMIN:      admin / admin123     (Acceso total)");
        System.out.println("   ➤ USUARIO:    usuario1 / user123   (Crear, leer, actualizar)");
        System.out.println("   ➤ SUPERVISOR: usuario2 / pass456   (Solo lectura)");
        
        System.out.println("\n" + "=".repeat(80));
        System.out.println("✨ Sistema listo para recibir peticiones");
        System.out.println("=".repeat(80) + "\n");
    }
}
