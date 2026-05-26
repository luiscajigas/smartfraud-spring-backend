package com.smartfraud.config;

import com.smartfraud.model.Administrador;
import com.smartfraud.model.Opcion;
import com.smartfraud.model.Role;
import com.smartfraud.model.Usuario;
import com.smartfraud.repository.OpcionRepository;
import com.smartfraud.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataSeeder {
    @Bean
    CommandLineRunner seedUsers(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            Usuario existente = usuarioRepository.findByUsername("admin").orElse(null);
            if (existente == null) {
                Administrador admin = new Administrador();
                admin.setUsername("admin");
                admin.setPassword(passwordEncoder.encode("12345"));
                admin.setRole(Role.ADMIN);
                admin.setArea("Administracion");
                admin.setEmail("admin@smartfraud.com");
                admin.setDireccion("N/A");
                admin.setTelefono("N/A");
                usuarioRepository.save(admin);
            } else {
                existente.setPassword(passwordEncoder.encode("12345"));
                if (existente.getRole() != Role.ADMIN) {
                    existente.setRole(Role.ADMIN);
                }
                if (existente.getEmail() == null) {
                    existente.setEmail("admin@smartfraud.com");
                }
                if (existente.getDireccion() == null) {
                    existente.setDireccion("N/A");
                }
                if (existente.getTelefono() == null) {
                    existente.setTelefono("N/A");
                }
                usuarioRepository.save(existente);
            }
        };
    }

    @Bean
    CommandLineRunner seedMenu(OpcionRepository opcionRepository) {
        return args -> {
            if (opcionRepository.count() > 0) {
                return;
            }

            Opcion raiz = new Opcion();
            raiz.setNombre("SmartFraud");
            opcionRepository.save(raiz);

            Opcion operaciones = new Opcion();
            operaciones.setNombre("Operaciones");
            operaciones.setPadre(raiz);
            opcionRepository.save(operaciones);

            Opcion dashboard = new Opcion();
            dashboard.setNombre("Dashboard");
            dashboard.setRuta("/dashboard");
            dashboard.setPadre(operaciones);
            opcionRepository.save(dashboard);

            Opcion transacciones = new Opcion();
            transacciones.setNombre("Transacciones");
            transacciones.setRuta("/transacciones");
            transacciones.setPadre(operaciones);
            opcionRepository.save(transacciones);

            Opcion alertas = new Opcion();
            alertas.setNombre("Alertas");
            alertas.setRuta("/alertas");
            alertas.setPadre(operaciones);
            opcionRepository.save(alertas);

            Opcion cuenta = new Opcion();
            cuenta.setNombre("Cuenta");
            cuenta.setPadre(raiz);
            opcionRepository.save(cuenta);

            Opcion perfil = new Opcion();
            perfil.setNombre("Perfil");
            perfil.setRuta("/perfil");
            perfil.setPadre(cuenta);
            opcionRepository.save(perfil);

            Opcion admin = new Opcion();
            admin.setNombre("Administración");
            admin.setPadre(raiz);
            opcionRepository.save(admin);

            Opcion usuarios = new Opcion();
            usuarios.setNombre("Usuarios");
            usuarios.setRuta("/usuarios");
            usuarios.setPadre(admin);
            opcionRepository.save(usuarios);

            Opcion estadisticas = new Opcion();
            estadisticas.setNombre("Estadísticas");
            estadisticas.setRuta("/estadisticas");
            estadisticas.setPadre(admin);
            opcionRepository.save(estadisticas);
        };
    }
}
