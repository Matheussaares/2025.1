import java.util.Scanner;

public class Main {

    // --- FUNÇÕES DE APOIO (Q1 e Q2) ---

    public static boolean buscarNome(Pessoa[] v, int qtd, String nomeBusca) {
        for (int i = 0; i < qtd; i++) {
            if (v[i].nome.equals(nomeBusca)) {
                return true;
            }
        }
        return false;
    }

    public static double calcularImc(double peso, double altura) {
        return peso / (altura * altura);
    }

    // --- FUNÇÃO Q1 (CADASTRAR) ---
    public static int cadastrarPessoa(Pessoa[] v, int qtd, Scanner input) {
        if (qtd == v.length) {
            System.out.println("ERRO: Vetor cheio!");
            return qtd;
        }

        Pessoa novaPessoa = new Pessoa();
        String nomeDigitado;
        boolean nomeJaExiste;

        do {
            System.out.print("Digite o nome: ");
            nomeDigitado = input.nextLine();
            nomeJaExiste = buscarNome(v, qtd, nomeDigitado);
            if (nomeJaExiste) {
                System.out.println("Nome ja existe. Digite outro.");
            }
        } while (nomeJaExiste);

        novaPessoa.nome = nomeDigitado;
        System.out.print("Digite a idade: ");
        novaPessoa.idade = input.nextInt();
        System.out.print("Digite o peso (kg): ");
        novaPessoa.peso = input.nextDouble();
        System.out.print("Digite a altura (m): ");
        novaPessoa.altura = input.nextDouble();
        input.nextLine(); // Limpa o buffer

        v[qtd] = novaPessoa;
        System.out.println("Pessoa cadastrada com sucesso!");
        return qtd + 1;
    }

    // --- FUNÇÃO Q2 (IMPRIMIR) ---
    public static void imprimirPessoas(Pessoa[] v, int qtd) {
        if (qtd == 0) {
            System.out.println("\nNenhuma pessoa cadastrada.");
            return;
        }
        for (int i = 0; i < qtd; i++) {
            Pessoa p = v[i];
            double imc = calcularImc(p.peso, p.altura);
            System.out.printf("  Nome: %s (Idade: %d, IMC: %.2f)\n", p.nome, p.idade, imc);
        }
    }

    // --- FUNÇÃO Q4 (ORDENAR) ---
    public static void insertionSortPorNome(Pessoa[] v, int qtd) {
        for (int i = 1; i < qtd; i++) {
            Pessoa pChave = v[i];
            int j = i - 1;
            while (j >= 0 && v[j].nome.compareTo(pChave.nome) > 0) {
                v[j + 1] = v[j];
                j = j - 1;
            }
            v[j + 1] = pChave;
        }
    }

    
    // --- MAIN (COM A LÓGICA QUE VOCÊ PEDIU) ---
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        Pessoa[] vetor = new Pessoa[5]; // Vetor com 5 vagas
        int quantidade = 0;
        String resposta = "s"; 

        // 1. Loop para cadastrar pessoas
        while (resposta.equalsIgnoreCase("s") && quantidade < vetor.length) {
            
            System.out.println("\n--- Cadastrando Pessoa " + (quantidade + 1) + " ---");
            quantidade = cadastrarPessoa(vetor, quantidade, input);

            if (quantidade < vetor.length) {
                System.out.print("\nDeseja incluir mais cadastros? (s/n): ");
                resposta = input.nextLine();
            } else {
                System.out.println("Vetor cheio!");
            }
        }

        // 2. Mostra antes de ordenar
        System.out.println("\n--- LISTA ANTES DA ORDENAÇÃO ---");
        imprimirPessoas(vetor, quantidade);

        // 3. Chama a Questão 4 para ordenar
        insertionSortPorNome(vetor, quantidade);

        // 4. Mostra depois de ordenar
        System.out.println("\n--- LISTA DEPOIS DA ORDENAÇÃO (Ordem Alfabética) ---");
        imprimirPessoas(vetor, quantidade);

        input.close(); 
    }
}