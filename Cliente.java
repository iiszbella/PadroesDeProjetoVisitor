public class Cliente implements Ecommerce {

    private int id;
    private String nome;

    public Cliente(int id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }

    @Override
    public String aceitar(Visitor visitor) {
        return visitor.exibirCliente(this);
    }
}
