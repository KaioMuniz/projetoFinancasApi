package br.com.cotiinformatica.domain.interfaces;

import java.util.List;
import java.util.UUID;

import br.com.cotiinformatica.domain.dtos.MovimentacaoRequest;
import br.com.cotiinformatica.domain.dtos.MovimentacaoResponse;

public interface MovimentacaoService {

	//Método abstrato
	MovimentacaoResponse criarMovimentacao(MovimentacaoRequest request, UUID usuarioId);
	
	//Método abstrato
	MovimentacaoResponse alterarMovimentacao(UUID id, MovimentacaoRequest request, UUID usuarioId);
	
	//Método abstrato
	MovimentacaoResponse excluirMovimentacao(UUID id, UUID usuarioId);
	
	//Método abstrato
	List<MovimentacaoResponse> consultarMovimentacoes(UUID usuarioId);
	
	//Método abstrato
	MovimentacaoResponse obterPorId(UUID id, UUID usuarioId);
}
