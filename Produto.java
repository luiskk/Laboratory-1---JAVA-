public class Produto {
    private String nome;
    private double preco;
    private Data dataValidade;

    // Construtor
    public Produto(String nome, double preco, Data dataValidade) {
        this.nome = nome;
        this.preco = preco;
        this.dataValidade = dataValidade;
    }

    // Getters e Setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

        public double getPreco() {
        return preco;
    }

    public void setPreco(double preco){
        this.preco = preco;
    }

    public Data getDataValidade() {
        return dataValidade;
    }

    public void setDataValidade(Data dataValidade) {
        this.dataValidade = dataValidade;
    }
    
    // Verifica se o produto está vencido em relação a uma data fornecida
    public boolean estaVencido(Data data) {
    if (this.dataValidade.getAno() < data.getAno()) {
        return true;
    } else if (this.dataValidade.getAno() == data.getAno()) {
        if (this.dataValidade.getMes() < data.getMes()) {
            return true;
        } else if (this.dataValidade.getMes() == data.getMes()) {
            if (this.dataValidade.getDia() < data.getDia()) {
                return true;
            }
        }
    }
    return false;
}
        
    @Override
    public String toString() {
        return "Produto{" +
                "nome='" + nome + '\'' +
                ", preco=" + preco +
                ", dataValidade = " + dataValidade.getDia() + "/" + dataValidade.getMes() + "/" + dataValidade.getAno() +  
                '}';
    }
}
