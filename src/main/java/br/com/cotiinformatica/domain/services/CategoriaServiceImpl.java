package br.com.cotiinformatica.domain.services;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.cotiinformatica.domain.dtos.CategoriaRequest;
import br.com.cotiinformatica.domain.dtos.CategoriaResponse;
import br.com.cotiinformatica.domain.entities.Categoria;
import br.com.cotiinformatica.domain.interfaces.CategoriaService;
import br.com.cotiinformatica.repositories.CategoriaRepository;

@Service
public class CategoriaServiceImpl implements CategoriaService {

	@Autowired
	private CategoriaRepository categoriaRepository;
	
	@Override
	public CategoriaResponse criarCategoria(CategoriaRequest request, UUID usuarioId) {

		var categoria = new Categoria();
		
		categoria.setId(UUID.randomUUID()); //gerando o ID da categoria
		categoria.setNome(request.nome()); //capturando o nome da categoria
		categoria.setUsuarioId(usuarioId); //capturando o id do usuário
		
		//salvar no banco de dados
		categoriaRepository.save(categoria);
		
		//Criando um record para retornar a resposta
		return new CategoriaResponse(categoria.getId(), categoria.getNome());
	}

	@Override
	public List<CategoriaResponse> consultarCategorias(UUID usuarioId) {

		//Consultando as categorias cadastradas por um determinado usuário
		var categorias = categoriaRepository.findAllByUsuarioId(usuarioId);
		
		//Criando uma lista do record
		var response = new ArrayList<CategoriaResponse>();
		for(var item : categorias) {
			response.add(new CategoriaResponse(item.getId(), item.getNome()));
		}
		
		return response;
	}

}