package com.seguridad.app.controller;

import com.seguridad.app.entity.Empleado;
import com.seguridad.app.service.EmpleadoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/empleados")
public class EmpleadoController {

    @Autowired
    private EmpleadoService empleadoService;

    @PostMapping
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<?> crearEmpleado(@Valid @RequestBody Empleado empleado) {
        try {
            System.out.println("\n➕ [POST] Creando nuevo empleado: " + empleado.getNombre() + " " + empleado.getApellido());
            Empleado nuevoEmpleado = empleadoService.crearEmpleado(empleado);
            System.out.println("✅ Empleado creado exitosamente con ID: " + nuevoEmpleado.getId());
            return new ResponseEntity<>(nuevoEmpleado, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            System.out.println("❌ Error al crear empleado: " + e.getMessage());
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<List<Empleado>> obtenerTodosLosEmpleados() {
        System.out.println("\n📋 [GET] Consultando todos los empleados");
        List<Empleado> empleados = empleadoService.obtenerTodosLosEmpleados();
        System.out.println("✅ Se encontraron " + empleados.size() + " empleados");
        return ResponseEntity.ok(empleados);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerEmpleadoPorId(@PathVariable Long id) {
        System.out.println("\n🔍 [GET] Buscando empleado con ID: " + id);
        Optional<Empleado> empleado = empleadoService.obtenerEmpleadoPorId(id);
        if (empleado.isPresent()) {
            System.out.println("✅ Empleado encontrado: " + empleado.get().getNombre());
            return ResponseEntity.ok(empleado.get());
        } else {
            System.out.println("❌ Empleado no encontrado con ID: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Empleado no encontrado con id: " + id);
        }
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<?> actualizarEmpleado(@PathVariable Long id, 
                                                @Valid @RequestBody Empleado empleado) {
        try {
            System.out.println("\n✏️ [PUT] Actualizando empleado con ID: " + id);
            Empleado empleadoActualizado = empleadoService.actualizarEmpleado(id, empleado);
            System.out.println("✅ Empleado actualizado: " + empleadoActualizado.getNombre() + " " + empleadoActualizado.getApellido());
            return ResponseEntity.ok(empleadoActualizado);
        } catch (RuntimeException e) {
            System.out.println("❌ Error al actualizar empleado: " + e.getMessage());
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> eliminarEmpleado(@PathVariable Long id) {
        try {
            System.out.println("\n🗑️ [DELETE] Eliminando empleado con ID: " + id);
            empleadoService.eliminarEmpleado(id);
            System.out.println("✅ Empleado eliminado exitosamente");
            return ResponseEntity.ok("Empleado eliminado exitosamente");
        } catch (RuntimeException e) {
            System.out.println("❌ Error al eliminar empleado: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
}
