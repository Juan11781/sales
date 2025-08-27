package sales.assesmen.service;

import org.springframework.stereotype.Service;

import sales.assesmen.entity.Producto;
import sales.assesmen.repository.ProductoRepository;

@Service
public class ProductoService {
	
	private final ProductoRepository productoRepository;

	public ProductoService(ProductoRepository productoRepository) {
		super();
		this.productoRepository = productoRepository;
	}
	
	
	public Producto updatePrice(Producto producto) {
		Producto productoDB =  productoRepository.getById(producto.getId());
		if(productoDB == null) {
		   throw new RuntimeException("Producto no encontrado");
		}
		
		
		productoDB.setPrecio(producto.getPrecio());
		productoRepository.save(productoDB);
		
		
		return productoDB;
	}

	
	

}
