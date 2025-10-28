public class Principal {
    public static void main(String[] args) {
        Loja loja = null;
        Produto produto = null;
        
        int inteiro2 = 0;
        while(inteiro2 != 3) {
            System.out.println("");
            System.out.println("--- MENU ---");
            System.out.println("Escolha uma opção: ");
            System.out.println("(1) Criar uma loja");
            System.out.println("(2) Criar um produto");
            System.out.println("(3) Sair");
            System.out.println("");

            inteiro2 = Teclado.leInt();
        
            switch(inteiro2) {
            case 1:
                   /// Verificação da classe Endereco
                //instância
                
                System.out.println("Digite os dados da loja:");
                System.out.print("Nome: ");
                String nomeLoja = Teclado.leString();
                System.out.print("Quantidade de funcionários: ");
                int quantidadeFuncionarios = Teclado.leInt();
                System.out.print("Salário base dos funcionários: ");
                double salarioBase = Teclado.leDouble();
                //Endereco e1 = new Endereco()
                System.out.println("Digite os dados do endereço");
                System.out.print("Nome da rua: ");
                String nomeDaRua = Teclado.leString();
                System.out.print("Cidade: ");
                String cidade = Teclado.leString();
                System.out.print("Estado: ");
                String estado = Teclado.leString();
                System.out.print("País: ");
                String pais = Teclado.leString();
                System.out.print("CEP: ");
                String cep = Teclado.leString();
                System.out.print("Número: ");
                String numero = Teclado.leString();
                System.out.print("Complemento: ");
                String complemento = Teclado.leString();      

                Endereco e1 = new Endereco(nomeDaRua, cidade, estado, pais, cep, numero, complemento);                
                //Criação da data
                System.out.println("Digite a data de fundação da Loja:");
                System.out.print("Dia: ");
                int dia = Teclado.leInt();
                System.out.print("Mês: ");
                int mes = Teclado.leInt();
                System.out.print("Ano: ");
                int ano = Teclado.leInt();
                Data d1 = new Data(dia, mes, ano);

                //Criação da loja
                loja = new Loja (nomeLoja, quantidadeFuncionarios, salarioBase, e1, d1, 100);
                break;

            case 2:
                System.out.print("Digite Qual o Produto:");
                String nome = Teclado.leString();
                System.out.print("Preço: ");
                double preco = Teclado.leDouble();
                System.out.println("Digite a data de validade do produto:");
                System.out.print("Dia: ");
                dia = Teclado.leInt();
                System.out.print("Mês: ");
                mes = Teclado.leInt();
                System.out.print("Ano: ");
                ano = Teclado.leInt();
                Data dataDeVali = new Data(dia, mes, ano);
                produto = new Produto (nome, preco, dataDeVali);
                System.out.println("Produto criado com sucesso!");
                break;

            case 3:
                System.out.println("Encerrando o programa...");
                break;
            default:
                System.out.println("Opção inválida");
                break;
            }
             if(loja != null && produto != null) { 
                inteiro2 = 3;
            }
        } 

        // Após sair do menu, verificar se os objetos foram criados
        if (loja != null && produto != null) {
            Data dataReferencia = new Data(20, 10, 2023);
            if (produto.estaVencido(dataReferencia)) {
                System.out.println("\nPRODUTO VENCIDO");
                System.out.println("\nInformações da produto:");
                System.out.println(produto);
            } else {
                System.out.println("\nPRODUTO NÃO VENCIDO");
                System.out.println("\nInformações da produto:");
                System.out.println(produto);
            }
            
            System.out.println("\nInformações da loja:");
            //loja.exibirDados(); 
            System.out.println(loja);
        } else {
            System.out.println("\nLoja ou produto não foram criados.");
        }
    }
}