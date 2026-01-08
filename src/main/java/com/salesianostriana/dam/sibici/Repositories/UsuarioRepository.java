package com.salesianostriana.dam.sibici.Repositories;

import com.salesianostriana.dam.sibici.Models.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}
