package com.salesianostriana.dam.sibici.Repositories;

import com.salesianostriana.dam.sibici.Models.Estacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EstacionRepository extends JpaRepository<Estacion, Long> {
}
