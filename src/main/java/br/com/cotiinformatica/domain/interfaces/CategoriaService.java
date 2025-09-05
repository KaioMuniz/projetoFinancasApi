package br.com.cotiinformatica.domain.interfaces;

import java.util.List;
import java.util.UUID;

import br.com.cotiinformatica.domain.dtos.CategoriaRequest;
import br.com.cotiinformatica.domain.dtos.CategoriaResponse;

public interface CategoriaService {

	//Método abstrato
	CategoriaResponse criarCategoria(CategoriaRequest request, UUID usuarioId);
	
	//Método abstrato
	List<CategoriaResponse> consultarCategorias(UUID usuarioId);
}