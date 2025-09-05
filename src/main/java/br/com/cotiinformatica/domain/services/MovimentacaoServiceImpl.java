package br.com.cotiinformatica.domain.services;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.cotiinformatica.domain.dtos.MovimentacaoRequest;
import br.com.cotiinformatica.domain.dtos.MovimentacaoResponse;
import br.com.cotiinformatica.domain.entities.Movimentacao;
import br.com.cotiinformatica.domain.enums.TipoMovimentacao;
import br.com.cotiinformatica.domain.exceptions.CategoriaNaoEncontradaException;
import br.com.cotiinformatica.domain.exceptions.MovimentacaoNaoEncontradaException;
import br.com.cotiinformatica.domain.interfaces.MovimentacaoService;
import br.com.cotiinformatica.repositories.CategoriaRepository;
import br.com.cotiinformatica.repositories.MovimentacaoRepository;

@Service
public class MovimentacaoServiceImpl implements MovimentacaoService {

	@Autowired
	private MovimentacaoRepository movimentacaoRepository;

	@Autowired
	private CategoriaRepository categoriaRepository;

	@Override
	public MovimentacaoResponse criarMovimentacao(MovimentacaoRequest request, UUID usuarioId) {

		// Verificar se a categoria não existe no banco de dados
		if (!categoriaRepository.existsById(request.categoriaId())) {
			throw new CategoriaNaoEncontradaException();
		}

		// Criando um objeto da entidade
		var movimentacao = new Movimentacao();

		// Capturar os dados da movimentação
		movimentacao.setId(UUID.randomUUID());
		movimentacao.setNome(request.nome());
		movimentacao.setData(request.data());
		movimentacao.setValor(request.valor());
		movimentacao.setTipo(TipoMovimentacao.valueOf(request.tipo()));
		movimentacao.setUsuarioId(usuarioId);
		movimentacao.setCategoria(categoriaRepository.findById(request.categoriaId()).get());

		// Salvar no banco de dados
		movimentacaoRepository.save(movimentacao);

		// Retornar os dados da resposta
		return toResponse(movimentacao);
	}

	@Override
	public MovimentacaoResponse alterarMovimentacao(UUID id, MovimentacaoRequest request, UUID usuarioId) {

		// Verificar se a movimentação não existe no banco de dados
		if (!movimentacaoRepository.existsById(id)) {
			throw new MovimentacaoNaoEncontradaException();
		}

		// Verificar se a categoria existe no banco de dados
		if (!categoriaRepository.existsById(request.categoriaId())) {
			throw new CategoriaNaoEncontradaException();
		}

		// Buscando a movimentação já existente no banco de dados
		var movimentacao = movimentacaoRepository.findById(id).get();

		// Alterar os dados da movimentação
		movimentacao.setNome(request.nome());
		movimentacao.setData(request.data());
		movimentacao.setValor(request.valor());
		movimentacao.setTipo(TipoMovimentacao.valueOf(request.tipo()));
		movimentacao.setUsuarioId(usuarioId);
		movimentacao.setCategoria(categoriaRepository.findById(request.categoriaId()).get());

		// Salvar no banco de dados
		movimentacaoRepository.save(movimentacao);

		// Retornar os dados da resposta
		return toResponse(movimentacao);
	}

	@Override
	public MovimentacaoResponse excluirMovimentacao(UUID id, UUID usuarioId) {

		// Verificar se a movimentação não existe no banco de dados
		if (!movimentacaoRepository.existsById(id)) {
			throw new MovimentacaoNaoEncontradaException();
		}

		// Buscando a movimentação já existente no banco de dados
		var movimentacao = movimentacaoRepository.findById(id).get();

		// Excluir no banco de dados
		movimentacaoRepository.delete(movimentacao);

		// Retornar os dados da resposta
		return toResponse(movimentacao);
	}

	@Override
	public List<MovimentacaoResponse> consultarMovimentacoes(UUID usuarioId) {

		// Consultando as movimentações cadastradas por um determinado usuário
		var movimentacoes = movimentacaoRepository.findAllByUsuarioId(usuarioId);

		// Criando uma lista do record
		var response = new ArrayList<MovimentacaoResponse>();
		for (var item : movimentacoes) {
			response.add(toResponse(item));
		}

		// Retorno os dados obtidos
		return response;

	}

	@Override
	public MovimentacaoResponse obterPorId(UUID id, UUID usuarioId) {

		// Verificar se a movimentação não existe no banco de dados
		if (!movimentacaoRepository.existsById(id)) {
			throw new MovimentacaoNaoEncontradaException();
		}

		// Buscando a movimentação já existente no banco de dados
		var movimentacao = movimentacaoRepository.findById(id).get();

		// Retornar os dados da resposta
		return toResponse(movimentacao);
	}

	private MovimentacaoResponse toResponse(Movimentacao movimentacao) {
		return new MovimentacaoResponse(movimentacao.getId(), movimentacao.getNome(), movimentacao.getData(),
				movimentacao.getValor(), movimentacao.getTipo().toString(), movimentacao.getCategoria().getId());
	}
}
