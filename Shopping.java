public class Shopping {
    private String nome;
    private Endereco endereco;
    private Loja[] lojas;

    public Shopping(String nome, Endereco endereco, int quantidadeMaximaLojas) {
        this.nome = nome;
        this.endereco = endereco;
        this.lojas = new Loja[quantidadeMaximaLojas];
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public Loja[] getLojas() {
        return lojas;
    }

    public void setLojas(Loja[] lojas) {
        this.lojas = lojas;
    }

    @Override
    public String toString() {
        return "Shopping{" +
                "nome='" + nome + '\'' +
                ", endereco=" + endereco +
                ", lojas=" + java.util.Arrays.toString(lojas) +
                '}';
    }

    public boolean insereLoja(Loja loja) {
        for (int i = 0; i < lojas.length; i++) {
            if (lojas[i] == null) {
                lojas[i] = loja;
                return true;
            }
        }
        return false;
    }

    public boolean removeLoja(String nomeLoja) {
        for (int i = 0; i < lojas.length; i++) {
            if (lojas[i] != null && lojas[i].getNome().equals(nomeLoja)) {
                lojas[i] = null;
                return true;
            }
        }
        return false;
    }
    
    public int quantidadeLojasPorTipo(String tipoLoja) {
        int quantidade = 0;
        for (Loja loja : lojas) {
            if (loja != null) {
                if (tipoLoja.equals("Cosmetico") && loja instanceof Cosmetico) {
                    quantidade++;
                } else if (tipoLoja.equals("Vestuario") && loja instanceof Vestuario) {
                    quantidade++;
                } else if (tipoLoja.equals("Bijuteria") && loja instanceof Bijuteria) {
                    quantidade++;
                } else if (tipoLoja.equals("Alimentacao") && loja instanceof Alimentacao) {
                    quantidade++;
                } else if (tipoLoja.equals("Informatica") && loja instanceof Informatica) {
                    quantidade++;
                }
            }
        }

        if (tipoLoja.equals("Cosmetico") || tipoLoja.equals("Vestuario") || tipoLoja.equals("Bijuteria") || tipoLoja.equals("Alimentacao") || tipoLoja.equals("Informatica"))
        {
            return quantidade;
        }
        else
        {
            return -1;
        }
    }

   public Informatica lojaSeguroMaisCaro() {
        Informatica lojaMaisCara = null;
        double maiorSeguro = 0;

        for (Loja loja : lojas) {
            if (loja instanceof Informatica) {
                Informatica lojaInformatica = (Informatica) loja;
                double valorSeguro = lojaInformatica.getSeguroEletronicos();
                if (valorSeguro > maiorSeguro) {
                    maiorSeguro = valorSeguro;
                    lojaMaisCara = lojaInformatica;
                }
            }
        }

        return lojaMaisCara;
    }
}