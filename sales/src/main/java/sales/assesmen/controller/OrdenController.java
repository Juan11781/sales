package sales.assesmen.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import sales.assesmen.entity.Orden;
import sales.assesmen.service.CompraService;

@RestController("sales/v1/orden")
public class OrdenController {
	
	private final CompraService compraService;
	
	public OrdenController(CompraService compraService) {
		super();
		this.compraService = compraService;
	}

	@PostMapping()
	public ResponseEntity<Orden> createSale() {
		return ResponseEntity.ok(compraService.comprar());
	}
	
	@GetMapping()
	public ResponseEntity<Orden> getOrden(@PathVariable("{id}")Long id){
		return ResponseEntity.ok(compraService.getById(id));
	}
	
}
