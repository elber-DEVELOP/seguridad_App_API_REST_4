package com.seguridad.app.init;

import com.seguridad.app.entity.Usuario;
import com.seguridad.app.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class PasswordInitializer implements CommandLineRunner {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("\n========================================");
        System.out.println("🔐 INICIALIZANDO SEGURIDAD DEL SISTEMA");
        System.out.println("========================================");
        
        var usuarios = usuarioRepository.findAll();
        
        System.out.println("📋 Usuarios encontrados: " + usuarios.size());
        
        for (Usuario usuario : usuarios) {
            if (!usuario.getContrasena().startsWith("$2a$")) {
                String contrasenaPlana = usuario.getContrasena();
                String contrasenaEncriptada = passwordEncoder.encode(contrasenaPlana);
                usuario.setContrasena(contrasenaEncriptada);
                usuarioRepository.save(usuario);
                System.out.println("✅ Contraseña encriptada para usuario: " + usuario.getUsuario());
            } else {
                System.out.println("✓ Usuario ya encriptado: " + usuario.getUsuario());
            }
        }
        
        System.out.println("\n========================================");
        System.out.println("✅ SISTEMA DE SEGURIDAD INICIALIZADO");
        System.out.println("========================================\n");
    }
}
