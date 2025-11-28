package prova;

import java.util.Scanner;

public class SistemaCadastro {

    private static Cadastro cadastro = new Cadastro();
    private static Scanner scanner = new Scanner(System.in);

  
    private static void exibirMenu() {
        System.out.println("\n--- Menu de Cadastro ---");
        System.out.println("1. Cadastrar Pessoa");
        System.out.println("2. Localizar CPF");
        System.out.println("3. Remover CPF");
        System.out.println("4. Sair");
        System.out.print("Escolha uma opção: ");
    }

 
    private static void tratarCadastro() {
       
        
        System.out.print("➡️ Digite o Nome: ");
        String nome = scanner.nextLine(); 
        
        System.out.print("➡️ Digite o CPF (somente números): ");
        String cpf = scanner.nextLine(); 

        if (cadastro.cadastrar(nome, cpf)) {
            System.out.println("✅ Cadastro realizado com sucesso!");
        } else {
            System.out.println("❌ ERRO: CPF já cadastrado. Cadastro não realizado.");
        }
    }

    private static void tratarLocalizacao() {
        System.out.print("Digite o CPF para localizar: ");
        String cpf = scanner.nextLine();
        
        Pessoa pessoa = cadastro.localizar(cpf);
        if (pessoa != null) {
            System.out.println("🔍 Pessoa Encontrada: " + pessoa);
        } else {
            System.out.println("❌ ERRO: CPF não encontrado no cadastro.");
        }
    }

    private static void tratarRemocao() {
        System.out.print("Digite o CPF para remover: ");
        String cpf = scanner.nextLine();
        
        if (cadastro.remover(cpf)) {
            System.out.println("🗑️ Pessoa com CPF " + cpf + " removida com sucesso!");
        } else {
            System.out.println("❌ ERRO: CPF não encontrado. Remoção não realizada.");
        }
    }

    
    public static void main(String[] args) {
        int opcao = 0;
        boolean sair = false;

        while (!sair) {
            exibirMenu();
            String opcaoLida = scanner.nextLine(); 

            try {
               
                try {
                    opcao = Integer.parseInt(opcaoLida);
                } catch (NumberFormatException e) {
                    
                    throw new OpcaoInvalidaException("A opção escolhida ('" + opcaoLida + "') não é um número válido.");
                }

           
                if (opcao < 1 || opcao > 4) {
                   
                    throw new OpcaoInvalidaException("Opção inválida: " + opcao + ". Escolha entre 1 e 4.");
                }

               
                switch (opcao) {
                    case 1:
                        tratarCadastro();
                        break;
                    case 2:
                        tratarLocalizacao();
                        break;
                    case 3:
                        tratarRemocao();
                        break;
                    case 4:
                        System.out.println("👋 Saindo do sistema. Até mais!");
                        sair = true;
                        break;
                }

            } catch (OpcaoInvalidaException e) {
               
                System.err.println("\n⚠️ ERRO (OpcaoInvalidaException): " + e.getMessage());
                System.err.println("Por favor, tente novamente com uma opção válida (1 a 4).");
            } catch (Exception e) {
             
                System.err.println("\n❌ ERRO INESPERADO: " + e.getMessage());
            }
        }
        scanner.close(); 
    }
}