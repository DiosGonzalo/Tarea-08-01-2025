package com.salesianostriana.dam.sibici.Models;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.proxy.HibernateProxy;

import java.util.List;
import java.util.Objects;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@RequiredArgsConstructor
@Entity
public class Estacion {
    @Id
    @GeneratedValue
    private Long id;
    private int numero;
    private String nombre;
    private String coordenadas;
    private int capacidad;

    @OneToMany(
            mappedBy = "estacion",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    @ToString.Exclude
    private List<Bicicleta> bicicletas;


    //metodis de utilidad

    public void addBicicleta(Bicicleta bicicleta){
        bicicletas.add(bicicleta);
        bicicleta.setEstacion(this);
    }
    public void removeBicicleta(Bicicleta bicicleta){
        bicicletas.remove(bicicleta);
        bicicleta.setEstacion(null);
    }

    @Override
    public final boolean equals(Object o) {
        if (this == o) return true;
        if (o == null) return false;
        Class<?> oEffectiveClass = o instanceof HibernateProxy ? ((HibernateProxy) o).getHibernateLazyInitializer().getPersistentClass() : o.getClass();
        Class<?> thisEffectiveClass = this instanceof HibernateProxy ? ((HibernateProxy) this).getHibernateLazyInitializer().getPersistentClass() : this.getClass();
        if (thisEffectiveClass != oEffectiveClass) return false;
        Estacion estacion = (Estacion) o;
        return getId() != null && Objects.equals(getId(), estacion.getId());
    }

    @Override
    public final int hashCode() {
        return this instanceof HibernateProxy ? ((HibernateProxy) this).getHibernateLazyInitializer().getPersistentClass().hashCode() : getClass().hashCode();
    }
}
