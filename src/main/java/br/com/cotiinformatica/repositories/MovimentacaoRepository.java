package br.com.cotiinformatica.repositories;

import java.util.List;
import java.util.UUID;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import br.com.cotiinformatica.domain.entities.Movimentacao;

@Repository
public interface MovimentacaoRepository extends MongoRepository<Movimentacao, UUID> {

	/*
	 * Método de consulta que retorne todas as
	 * movimentações do banco de dados MongoDB
	 * que pertençam a um determinado usuário (usuarioId)
	 */
	List<Movimentacao> findAllByUsuarioId(UUID usuarioId);
}
