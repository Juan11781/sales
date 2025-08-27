package sales.assesmen.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

import sales.assesmen.entity.Producto;
import sales.assesmen.service.ProductoService;

@RestController("sales/v1/producto")
public class ProductoController {

	private final ProductoService productoService;

	
	public ProductoController(ProductoService productoService) {
		super();
		this.productoService = productoService;
	}



	@PutMapping("{id}")
	public ResponseEntity<Producto> updatePrecioProductor(@PathVariable("id")Producto producto){
		return updatePrecio(producto);
	}
	
	private ResponseEntity<Producto> updatePrecio(Producto producto) {
		try {
			return  ResponseEntity.ok(productoService.updatePrice(producto)); 
		}catch(RuntimeException ex) {
			return   ResponseEntity.status(HttpStatus.NOT_FOUND).body(new Producto());
		}
	
	}
}
