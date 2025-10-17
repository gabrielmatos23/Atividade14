public class Pedido {
    private int id;
    private String cliente;
    private StatusPedido status;

    public Pedido(int id, String cliente) {
        this.id = id;
        this.cliente = cliente;
        this.status = StatusPedido.NOVO; // todo pedido começa como "NOVO"
    }

    public void atualizarStatus(StatusPedido novoStatus) {
        this.status = novoStatus;
        System.out.println("Status do pedido atualizado para: " + status);
    }

    public void exibirDetalhes() {
        System.out.println("Pedido ID: " + id);
        System.out.println("Cliente: " + cliente);
        System.out.println("Status: " + status);
    }
}

