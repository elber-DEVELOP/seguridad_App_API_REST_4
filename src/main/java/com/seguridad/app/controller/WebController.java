package com.seguridad.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

@Controller
public class WebController {

    @GetMapping("/")
    public String index() {
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String login() {
        System.out.println("\n🔐 [WEB] Acceso a página de login");
        return "login";
    }

    @GetMapping("/home")
    public String home(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        String roles = auth.getAuthorities().toString();
        
        System.out.println("\n🏠 [WEB] Usuario '" + username + "' accedió a home con roles: " + roles);
        
        model.addAttribute("username", username);
        model.addAttribute("roles", roles);
        
        return "home";
    }
    
    @GetMapping("/empleados")
    public String empleados(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        String roles = auth.getAuthorities().toString();
        
        boolean isAdmin = auth.getAuthorities().stream()
            .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        boolean canEdit = auth.getAuthorities().stream()
            .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN") || a.getAuthority().equals("ROLE_USER"));
        
        System.out.println("\n👥 [WEB] Usuario '" + username + "' accedió a la gestión de empleados");
        System.out.println("   ➤ Roles: " + roles);
        System.out.println("   ➤ Es Admin: " + isAdmin);
        System.out.println("   ➤ Puede Editar: " + canEdit);
        
        model.addAttribute("username", username);
        model.addAttribute("isAdmin", isAdmin);
        model.addAttribute("canEdit", canEdit);
        
        return "empleados";
    }
}
