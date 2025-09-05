package br.com.cotiinformatica.domain.dtos;

import java.util.UUID;

public record CategoriaResponse(
		UUID id,
		String nome
		) {
}
