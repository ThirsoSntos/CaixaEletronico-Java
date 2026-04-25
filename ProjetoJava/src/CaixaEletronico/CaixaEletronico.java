package CaixaEletronico;

public class CaixaEletronico implements ICaixaEletronico {

    private int[][] cedulas = {
        {100, 500},
        { 50, 200},
        { 20, 300},
        { 10, 350},
        {  5, 450},
        {  2, 500},
        {200, 200},

  
    };

    private int cotaMinima = 0;

    private final int MAX_CEDULAS = 30;

  
    public String pegaValorTotalDisponivel() {
        int total = 0;
        for (int i = 0; i < cedulas.length; i++) {
            total = total + (cedulas[i][0] * cedulas[i][1]);
        }
        return "Valor total disponivel no caixa: R$ " + total;
    }


    public String pegaRelatorioCedulas() {
        StringBuilder relatorio = new StringBuilder();
        relatorio.append("=== Relatorio de Cedulas ===\n");
        relatorio.append("Nota        Quantidade\n");
        relatorio.append("----------------------\n");
        for (int i = 0; i < cedulas.length; i++) {
            relatorio.append("R$ " + cedulas[i][0] + "         " + cedulas[i][1] + " notas\n");
        }
        relatorio.append("----------------------\n");
        relatorio.append(pegaValorTotalDisponivel());
        return relatorio.toString();
    }

    
    public String reposicaoCedulas(Integer cedula, Integer quantidade) {
        if (quantidade <= 0) {
            return "Quantidade invalida! Use um valor maior que zero.";
        }
        for (int i = 0; i < cedulas.length; i++) {
            if (cedulas[i][0] == cedula) {
                cedulas[i][1] = cedulas[i][1] + quantidade;
                return "Reposicao realizada! " + quantidade + " nota(s) de R$ " + cedula + " adicionadas.";
            }
        }
        return "Cedula de R$ " + cedula + " nao existe. Valores aceitos: 2, 5, 10, 20, 50, 100.";
    }

    
    public String armazenaCotaMinima(Integer minimo) {
        if (minimo < 0) {
            return "Valor invalido! A cota minima nao pode ser negativa.";
        }
        this.cotaMinima = minimo;
        if (!caixaEstaOperacional()) {
            return "Cota minima definida: R$ " + minimo + "\nATENCAO: Caixa Vazio! Chame o Operador.";
        }
        return "Cota minima definida com sucesso: R$ " + minimo;
    }


    public String sacar(Integer valor) {
        if (!caixaEstaOperacional()) {
            return "Caixa Vazio: Chame o Operador";
        }
        if (valor <= 0) {
            return "Valor invalido! Digite um valor maior que zero.";
        }

        int[] notasUsadas = new int[cedulas.length];
        int valorRestante = valor;
        int totalNotasEmitidas = 0;

        for (int i = 0; i < cedulas.length; i++) {
            int qtdNecessaria = valorRestante / cedulas[i][0];
            int qtdAUsar = Math.min(qtdNecessaria, cedulas[i][1]);
            qtdAUsar = Math.min(qtdAUsar, MAX_CEDULAS - totalNotasEmitidas);
            notasUsadas[i] = qtdAUsar;
            valorRestante = valorRestante - (qtdAUsar * cedulas[i][0]);
            totalNotasEmitidas = totalNotasEmitidas + qtdAUsar;
        }

        if (valorRestante != 0) {
            return "Nao Temos Notas Para Este Saque de R$ " + valor;
        }
        if (totalNotasEmitidas > MAX_CEDULAS) {
            return "Saque nao realizado! Limite de " + MAX_CEDULAS + " cedulas excedido.";
        }

        for (int i = 0; i < cedulas.length; i++) {
            cedulas[i][1] = cedulas[i][1] - notasUsadas[i];
        }

        StringBuilder resposta = new StringBuilder();
        resposta.append("=== Saque Realizado com Sucesso! ===\n");
        resposta.append("Valor sacado: R$ " + valor + "\n");
        resposta.append("Cedulas entregues:\n");
        for (int i = 0; i < cedulas.length; i++) {
            if (notasUsadas[i] > 0) {
                resposta.append("  " + notasUsadas[i] + " nota(s) de R$ " + cedulas[i][0] + "\n");
            }
        }
        resposta.append("Total de cedulas emitidas: " + totalNotasEmitidas);
        if (!caixaEstaOperacional()) {
            resposta.append("\n\nATENCAO: Caixa Vazio! Chame o Operador.");
        }
        return resposta.toString();
    }

    private boolean caixaEstaOperacional() {
        int totalAtual = 0;
        for (int i = 0; i < cedulas.length; i++) {
            totalAtual = totalAtual + (cedulas[i][0] * cedulas[i][1]);
        }
        return totalAtual > cotaMinima;
    }

}