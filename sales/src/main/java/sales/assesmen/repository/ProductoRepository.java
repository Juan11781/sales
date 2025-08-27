package sales.assesmen.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import sales.assesmen.entity.Producto;

public interface ProductoRepository extends JpaRepository<Producto,Long>{

}
