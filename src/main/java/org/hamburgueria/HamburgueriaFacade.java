package org.hamburgueria;

public class HamburgueriaFacade {

    private Cozinha cozinha;
    private Pagamento pagamento;
    private Entrega entrega;

    public HamburgueriaFacade() {
        this.cozinha = new Cozinha();
        this.pagamento = new Pagamento();
        this.entrega = new Entrega();
    }

    public String fazerPedido(String pedido, double valor) {

        String preparo = cozinha.preparar(pedido);
        String pagamentoStatus = pagamento.pagar(valor);
        String entregaStatus = entrega.enviar();

        return preparo + " | " + pagamentoStatus + " | " + entregaStatus;
    }
}