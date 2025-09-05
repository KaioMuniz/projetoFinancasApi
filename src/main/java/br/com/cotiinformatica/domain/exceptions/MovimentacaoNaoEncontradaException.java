package br.com.cotiinformatica.domain.exceptions;

public class MovimentacaoNaoEncontradaException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	/*
	 * Sobrescrita de método (override)
	 * A subclasse (classe filha) herda modifica o método da superclasse (classe pai)
	 */
	@Override
	public String getMessage() {	
		return "Movimentação não encontrada. Verifique o ID informado.";
	}
}
