package sales.assesmen.service;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import sales.assesmen.entity.Orden;
import sales.assesmen.entity.Producto;
import sales.assesmen.entity.Sucursal;
import sales.assesmen.repository.OrdenRepository;
import sales.assesmen.repository.ProductoRepository;

@Transactional
@Service
public class CompraService {
	private OrdenRepository ordenRepository;
	private ProductoRepository productoRepository;
	
	
	
	public CompraService(OrdenRepository ordenRepository, ProductoRepository productoRepository) {
		super();
		this.ordenRepository = ordenRepository;
		this.productoRepository = productoRepository;
	}

	public Orden comprar() {

		Producto producto  = new Producto(null,"12345","Esmeriladora",new BigDecimal(10));
		Producto producto2  = new Producto(null,"123456","PalaRedondad",new BigDecimal(15));
		Sucursal sucursal = new Sucursal("CDMX");
		Orden orden = new Orden();
		orden.setSucursal(sucursal);
		orden.getProductos().add(producto);
		orden.getProductos().add(producto2);
		return ordenRepository.save(orden);
		
	}
	
	//@Transactional(read =true)
	public Orden getById(Long id) {
		return ordenRepository.getById(id);
	}
}
