public class Loja
{
    // Etapa 1: ATRIBUTOS
    private String nome;
    private int quantidadeFuncionarios;
    private double salarioBaseFuncionario;
    private Endereco endereco; // Etapa 2: Associação com a classe Endereco
    private Data dataFundacao; // Etapa 2: Associação com a classe DataDataFundacao
    private Produto[] estoqueProdutos; // Etapa 4: array de Produtos
    private int capacidadeEstoque;

    // Etapa 1: CONSTRUTOR recebe parâmetros para inicializar todos os atributo
    public Loja (String nome, int quantidadeFuncionarios, double salarioBaseFuncionario, Endereco endereco, Data dataFundacao, int capacidadeEstoque)
    {
        this.nome = nome;
        this.quantidadeFuncionarios = quantidadeFuncionarios;
        this.salarioBaseFuncionario = salarioBaseFuncionario;
        this.endereco = endereco;
        this.dataFundacao = dataFundacao;
        this.estoqueProdutos = new Produto [capacidadeEstoque];
    }   

    // Etapa 1: CONSTRUTOR inicializar o nome e a quantidade de funcionários, colocando -1 no salário base dos funcionários.
    public Loja (String nome, int quantidadeFuncionarios, Endereco endereco, Data dataFundacao, int capacidadeEstoque)
    {
        this.nome = nome;
        this.quantidadeFuncionarios = quantidadeFuncionarios;       
        this.salarioBaseFuncionario = -1;
        this.endereco = endereco;
        this.dataFundacao = dataFundacao;
        this.estoqueProdutos = new Produto [capacidadeEstoque];
    }

    // Etapa 1: MÉTODOS DE ACESSO
    public void setNome (String nome)
    {
        this.nome = nome;
    } 

    public String getNome ()
    {
        return this.nome;
    }

    public void setQuantidadeFuncionarios (int quantidadeFuncionarios)
    {
        this.quantidadeFuncionarios = quantidadeFuncionarios;
    }

    public int getQuantidadeFuncionarios ()
    {
        return this.quantidadeFuncionarios;
    }

    public void setSalarioBaseFuncionario (double salarioBaseFuncionario)
    {
        this.salarioBaseFuncionario = salarioBaseFuncionario;
    }

    public double getSalarioBaseFuncionario ()
    {
        return this.salarioBaseFuncionario;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public Data getDataFundacao() {
        return dataFundacao;
    }

    public void setDataFundacao(Data dataFundacao) {
        this.dataFundacao = dataFundacao;
    }

    public Produto[] getEstoqueProdutos() {
        return estoqueProdutos;
    }

    public void setEstoqueProdutos(Produto[] estoqueProdutos) {
        this.estoqueProdutos = estoqueProdutos;
    }

    public int getCapacidadeEstoque() {
        return capacidadeEstoque;
    }

    public void setCapacidadeEstoque(int capacidadeEstoque) {
        this.capacidadeEstoque = capacidadeEstoque;
    }

      public boolean insereProduto(Produto produto) {
        for (int i = 0; i < this.estoqueProdutos.length; i++) {
            if (this.estoqueProdutos[i] == null) {
                this.estoqueProdutos[i] = produto;
                return true;
            }
        }
        return false; // Estoque cheio
    }

    public boolean removeProduto(String nomeProduto) {
        for (int i = 0; i < this.estoqueProdutos.length; i++) {
            if (this.estoqueProdutos[i] != null && this.estoqueProdutos[i].getNome().equals(nomeProduto)) {
                this.estoqueProdutos[i] = null;
                return true;
            }
        }
        return false; // Produto não encontrado
    }

    public void imprimeProdutos() {
        System.out.println("Produtos em estoque na loja " + this.nome + ":");
        for (int i = 0; i < this.estoqueProdutos.length; i++) {
            if (this.estoqueProdutos[i] != null) {
               System.out.println(this.estoqueProdutos[i]);
            }
        }
    }

    @Override
    public String toString() {
    return "Loja{" +
            "nome='" + nome + '\'' +
            ", quantidadeFuncionarios=" + quantidadeFuncionarios +
            ", salarioBaseFuncionario=" + salarioBaseFuncionario +
            ", endereco=" + endereco +
            ", dataFundacao = " + dataFundacao.getDia() + "/" + dataFundacao.getMes() + "/" + dataFundacao.getAno() +
            ", capacidadeEstoque=" + capacidadeEstoque +
            '}';
    }

    public double gastosComSalario ()
    {
        if (this.salarioBaseFuncionario == -1) {
            return -1;
        }
        else {
            return this.quantidadeFuncionarios * this.salarioBaseFuncionario;
        }
    }

    public char tamanhoDaLoja ()
    {
        if (this.quantidadeFuncionarios <= 10) {
            return 'P';
        } 
        else if (this.quantidadeFuncionarios <= 30) {
            return 'M';
        } 
        else {
            return 'G';
        }
    }

}
