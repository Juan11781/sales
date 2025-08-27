package sales.assesmen.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import sales.assesmen.entity.Orden;

public interface OrdenRepository extends JpaRepository<Orden, Long> {

}
