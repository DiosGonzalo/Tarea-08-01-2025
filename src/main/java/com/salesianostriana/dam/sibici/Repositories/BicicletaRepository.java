package com.salesianostriana.dam.sibici.Repositories;

import com.salesianostriana.dam.sibici.Models.Bicicleta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BicicletaRepository extends JpaRepository<Bicicleta, Long> {
}
