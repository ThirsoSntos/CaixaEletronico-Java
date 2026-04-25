package CaixaEletronico;

public interface ICaixaEletronico {
	/**
	 * Interface (contrato) do Caixa Eletrônico.
	 *	
	 * Uma interface em Java é como uma "lista de regras" que uma classe deve seguir.
	 * Aqui definimos quais métodos o CaixaEletronico DEVE ter.
	 */
	
	  
	    /**
	     * Retorna o valor total disponível no caixa.
	     * Exemplo de retorno: "Valor total disponível: R$ 5000"
	     */
	    public String pegaValorTotalDisponivel();
	 
	    /**
	     * Efetua um saque no caixa eletrônico.
	     * @param valor - o quanto o cliente quer sacar
	     * Exemplo de retorno: "Notas: 1x100, 2x50" ou mensagem de erro
	     */
	    public String sacar(Integer valor);
	 
	    /**
	     * Retorna um relatório com a quantidade de cada cédula disponível.
	     * Exemplo de retorno: "R$100: 10 notas | R$50: 20 notas ..."
	     
	    public String pegaRelatorioCedulas();
	 
	    /**
	     * Adiciona mais cédulas ao caixa (reposição).
	     * @param cedula    - o valor da nota (ex: 100, 50, 20...)
	     * @param quantidade - quantas notas serão adicionadas
	     */
	    public String reposicaoCedulas(Integer cedula, Integer quantidade);
	 
	    /**
	     * Define o valor mínimo que o caixa deve ter para continuar atendendo.
	     * Se o total cair abaixo desse valor, o caixa para de funcionar.
	     * @param minimo - valor mínimo em reais
	     */
	    public String armazenaCotaMinima(Integer minimo);

		String pegaRelatorioCedulas();
	}
	 

