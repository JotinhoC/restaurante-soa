package br.edu.soa.restaurante.dominio;

public record Mesa(
	    // Identificação técnica do registro.
	    long id,
	    // Número da mesa mostrado aos funcionários.
	    int numero,
	    // Usa o enum LIVRE/OCUPADA criado na aula 13.
	    SituacaoMesa situacao) {

}
