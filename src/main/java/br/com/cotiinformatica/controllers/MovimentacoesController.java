package br.com.cotiinformatica.controllers;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.cotiinformatica.components.JwtComponent;
import br.com.cotiinformatica.domain.dtos.MovimentacaoRequest;
import br.com.cotiinformatica.domain.dtos.MovimentacaoResponse;
import br.com.cotiinformatica.domain.interfaces.MovimentacaoService;
import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/v1/movimentacoes")
public class MovimentacoesController {

	@Autowired
	private MovimentacaoService movimentacaoService;
	
	@Autowired
	private JwtComponent jwtComponent;

	@PostMapping
	public ResponseEntity<MovimentacaoResponse> post(@RequestBody MovimentacaoRequest request, HttpServletRequest http) {
		var response = movimentacaoService.criarMovimentacao(request, jwtComponent.getUser(http));
		return ResponseEntity.ok(response);
	}

	@PutMapping("{id}")
	public ResponseEntity<MovimentacaoResponse> put(@PathVariable UUID id, @RequestBody MovimentacaoRequest request, HttpServletRequest http) {
		var response = movimentacaoService.alterarMovimentacao(id, request, jwtComponent.getUser(http));
		return ResponseEntity.ok(response);
	}

	@DeleteMapping("{id}")
	public ResponseEntity<MovimentacaoResponse> delete(@PathVariable UUID id, HttpServletRequest http) {
		var response = movimentacaoService.excluirMovimentacao(id, jwtComponent.getUser(http));
		return ResponseEntity.ok(response);
	}

	@GetMapping
	public ResponseEntity<List<MovimentacaoResponse>> getAll(HttpServletRequest http) {
		var response = movimentacaoService.consultarMovimentacoes(jwtComponent.getUser(http));
		return ResponseEntity.ok(response);
	}

	@GetMapping("{id}")
	public ResponseEntity<MovimentacaoResponse> getById(@PathVariable UUID id, HttpServletRequest http) {
		var response = movimentacaoService.obterPorId(id, jwtComponent.getUser(http));
		return ResponseEntity.ok(response);
	}
}
