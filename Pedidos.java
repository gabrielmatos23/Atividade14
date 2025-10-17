public class Pedidos {
    private Cliente cliente;

    public Pedidos(Cliente cliente) {
        this.cliente = cliente;
    }

    public void imprimirEnderecoCliente() {
        if (cliente == null) return;

        Endereco endereco = cliente.obterEndereco();
        if (endereco == null) return;

        Rua rua = endereco.obterRua();
        System.out.println(rua);
    }
}

class Cliente {
    private Endereco endereco;
    public Endereco obterEndereco() { return endereco; }
}

class Endereco {
    private Rua rua;
    public Rua obterRua() { return rua; }
}

class Rua {
    private String nome;
    public Rua(String nome) { this.nome = nome; }
    @Override
    public String toString() { return nome; }
}
