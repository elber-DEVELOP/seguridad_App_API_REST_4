package com.seguridad.app.service;

import com.seguridad.app.entity.Empleado;
import com.seguridad.app.repository.EmpleadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class EmpleadoService {

    @Autowired
    private EmpleadoRepository empleadoRepository;

    public Empleado crearEmpleado(Empleado empleado) {
        if (empleado.getDocumento() != null && 
            empleadoRepository.existsByDocumento(empleado.getDocumento())) {
            throw new RuntimeException("Ya existe un empleado con el documento: " + empleado.getDocumento());
        }
        return empleadoRepository.save(empleado);
    }

    public List<Empleado> obtenerTodosLosEmpleados() {
        return empleadoRepository.findAll();
    }

    public Optional<Empleado> obtenerEmpleadoPorId(Long id) {
        return empleadoRepository.findById(id);
    }

    public Optional<Empleado> obtenerEmpleadoPorDocumento(String documento) {
        return empleadoRepository.findByDocumento(documento);
    }

    public Empleado actualizarEmpleado(Long id, Empleado empleadoActualizado) {
        Empleado empleadoExistente = empleadoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Empleado no encontrado con id: " + id));

        if (empleadoActualizado.getDocumento() != null && 
            !empleadoActualizado.getDocumento().equals(empleadoExistente.getDocumento()) &&
            empleadoRepository.existsByDocumento(empleadoActualizado.getDocumento())) {
            throw new RuntimeException("Ya existe un empleado con el documento: " + empleadoActualizado.getDocumento());
        }

        empleadoExistente.setNombre(empleadoActualizado.getNombre());
        empleadoExistente.setApellido(empleadoActualizado.getApellido());
        empleadoExistente.setDocumento(empleadoActualizado.getDocumento());
        empleadoExistente.setCargo(empleadoActualizado.getCargo());
        empleadoExistente.setTelefono(empleadoActualizado.getTelefono());
        empleadoExistente.setEmail(empleadoActualizado.getEmail());

        return empleadoRepository.save(empleadoExistente);
    }

    public void eliminarEmpleado(Long id) {
        if (!empleadoRepository.existsById(id)) {
            throw new RuntimeException("Empleado no encontrado con id: " + id);
        }
        empleadoRepository.deleteById(id);
    }
}
