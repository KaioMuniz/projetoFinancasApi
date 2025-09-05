package br.com.cotiinformatica.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.cotiinformatica.components.JwtComponent;
import br.com.cotiinformatica.domain.dtos.CategoriaRequest;
import br.com.cotiinformatica.domain.dtos.CategoriaResponse;
import br.com.cotiinformatica.domain.interfaces.CategoriaService;
import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/v1/categorias")
public class CategoriasController {

	@Autowired
	private CategoriaService categoriaService;
	
	@Autowired
	private JwtComponent jwtComponent;

	@PostMapping
	public ResponseEntity<CategoriaResponse> post(@RequestBody CategoriaRequest request, HttpServletRequest http) {
		var response = categoriaService.criarCategoria(request, jwtComponent.getUser(http));
		return ResponseEntity.ok(response);
	}

	@GetMapping
	public ResponseEntity<List<CategoriaResponse>> getAll(HttpServletRequest http) {
		var response = categoriaService.consultarCategorias(jwtComponent.getUser(http));
		return ResponseEntity.ok(response);
	}
}
