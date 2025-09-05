package br.com.cotiinformatica.repositories;

import java.util.List;
import java.util.UUID;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import br.com.cotiinformatica.domain.entities.Categoria;

@Repository
public interface CategoriaRepository extends MongoRepository<Categoria, UUID> {

	/*
	 * Método de consulta que retorne todas as
	 * categorias do banco de dados MongoDB
	 * que pertençam a um determinado usuário (usuarioId)
	 */
	List<Categoria> findAllByUsuarioId(UUID usuarioId);
}