package br.edu.soa.restaurante.dominio;

import java.math.BigDecimal;

public record Produto(
	    // Identificação técnica do produto.
	    long id,
	    // Identificação da categoria à qual o produto pertence.
	    long categoriaId,
	    String nome,
	    String descricao,
	    // Caminho ou URL que a interface usará para apresentar a imagem.
	    String imagem,
	    // Valor decimal usado nas novas inclusões em pedidos.
	    BigDecimal preco,
	    // Por exemplo: Copo de 500 ml ou Serve duas pessoas.
	    String porcao,
	    // Indicação considerada pela aplicação ao incluir o produto.
	    boolean disponivel) {

}
