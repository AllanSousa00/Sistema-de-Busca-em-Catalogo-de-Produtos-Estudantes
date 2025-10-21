import java.util.Arrays;
import java.util.Scanner;

class Estudante {
    private int matricula;
    private String nome;
    private double nota;
    
    public Estudante(int matricula, String nome, double nota) {
        this.matricula = matricula;
        this.nome = nome;
        this.nota = nota;
    }
    
    public int getMatricula() {
        return matricula;
    }
    
    public String getNome() {
        return nome;
    }
    
    public double getNota() {
        return nota;
    }
    
    @Override
    public String toString() {
        return String.format("Matrícula: %d, Nome: %-15s, Nota: %.1f", 
                           matricula, nome, nota);
    }
}

public class Sistema {
    private Estudante[] estudantes;
    private int tamanho;
    private int comparacoes;
    
    public Sistema(int capacidade) {
        this.estudantes = new Estudante[capacidade];
        this.tamanho = 0;
        this.comparacoes = 0;
    }
    
    /**
     * Adiciona um estudante ao array
     */
    public void adicionarEstudante(int matricula, String nome, double nota) {
        if (tamanho >= estudantes.length) {
            System.out.println("Array cheio! Não é possível adicionar mais estudantes.");
            return;
        }
        estudantes[tamanho++] = new Estudante(matricula, nome, nota);
    }
    
    /**
     * Ordena o array de estudantes por matrícula usando Quicksort
     */
    public void ordenarPorMatricula() {
        quicksort(0, tamanho - 1);
        System.out.println("Array ordenado por matrícula!");
    }
    
    private void quicksort(int inicio, int fim) {
        if (inicio < fim) {
            int indicePivo = particionar(inicio, fim);
            quicksort(inicio, indicePivo - 1);
            quicksort(indicePivo + 1, fim);
        }
    }
    
    private int particionar(int inicio, int fim) {
        int pivo = estudantes[fim].getMatricula();
        int i = inicio - 1;
        
        for (int j = inicio; j < fim; j++) {
            if (estudantes[j].getMatricula() <= pivo) {
                i++;
                trocar(i, j);
            }
        }
        trocar(i + 1, fim);
        return i + 1;
    }
    
    private void trocar(int i, int j) {
        Estudante temp = estudantes[i];
        estudantes[i] = estudantes[j];
        estudantes[j] = temp;
    }
    
    /**
     * Busca binária ITERATIVA por matrícula
     */
    public ResultadoBusca buscaBinariaIterativa(int matricula) {
        comparacoes = 0;
        int esquerda = 0;
        int direita = tamanho - 1;
        
        while (esquerda <= direita) {
            comparacoes++;
            int meio = esquerda + (direita - esquerda) / 2;
            
            if (estudantes[meio].getMatricula() == matricula) {
                return new ResultadoBusca(estudantes[meio], meio, comparacoes, "Iterativa");
            }
            
            if (estudantes[meio].getMatricula() < matricula) {
                esquerda = meio + 1;
            } else {
                direita = meio - 1;
            }
        }
        
        return new ResultadoBusca(null, -1, comparacoes, "Iterativa");
    }
    
    /**
     * Busca binária RECURSIVA por matrícula
     */
    public ResultadoBusca buscaBinariaRecursiva(int matricula) {
        comparacoes = 0;
        int resultado = buscaRecursiva(0, tamanho - 1, matricula);
        
        if (resultado != -1) {
            return new ResultadoBusca(estudantes[resultado], resultado, comparacoes, "Recursiva");
        } else {
            return new ResultadoBusca(null, -1, comparacoes, "Recursiva");
        }
    }
    
    private int buscaRecursiva(int esquerda, int direita, int matricula) {
        if (esquerda > direita) {
            return -1;
        }
        
        comparacoes++;
        int meio = esquerda + (direita - esquerda) / 2;
        
        if (estudantes[meio].getMatricula() == matricula) {
            return meio;
        }
        
        if (estudantes[meio].getMatricula() < matricula) {
            return buscaRecursiva(meio + 1, direita, matricula);
        } else {
            return buscaRecursiva(esquerda, meio - 1, matricula);
        }
    }
    
    /**
     * Encontra a posição de inserção para manter o array ordenado
     */
    public int encontrarPosicaoInsercao(int matricula) {
        int esquerda = 0;
        int direita = tamanho - 1;
        int posicao = 0;
        
        while (esquerda <= direita) {
            int meio = esquerda + (direita - esquerda) / 2;
            
            if (estudantes[meio].getMatricula() == matricula) {
                return meio; // Matrícula já existe
            }
            
            if (estudantes[meio].getMatricula() < matricula) {
                esquerda = meio + 1;
                posicao = meio + 1;
            } else {
                direita = meio - 1;
                posicao = meio;
            }
        }
        
        return posicao;
    }
    
    /**
     * Insere um estudante mantendo o array ordenado
     */
    public void inserirOrdenado(int matricula, String nome, double nota) {
        if (tamanho >= estudantes.length) {
            System.out.println("Array cheio! Não é possível adicionar mais estudantes.");
            return;
        }
        
        int posicao = encontrarPosicaoInsercao(matricula);
        
        // Desloca elementos para a direita
        for (int i = tamanho; i > posicao; i--) {
            estudantes[i] = estudantes[i - 1];
        }
        
        estudantes[posicao] = new Estudante(matricula, nome, nota);
        tamanho++;
        System.out.println("Estudante inserido na posição " + posicao + " mantendo a ordenação!");
    }
    
    /**
     * Exibe todos os estudantes
     */
    public void mostrarEstudantes() {
        if (tamanho == 0) {
            System.out.println("Nenhum estudante cadastrado!");
            return;
        }
        
        System.out.println("\n=== LISTA DE ESTUDANTES ===");
        for (int i = 0; i < tamanho; i++) {
            System.out.println("[" + i + "] " + estudantes[i]);
        }
        System.out.println("Total: " + tamanho + " estudantes\n");
    }
    
    /**
     * Verifica se o array está ordenado
     */
    public boolean estaOrdenado() {
        for (int i = 1; i < tamanho; i++) {
            if (estudantes[i].getMatricula() < estudantes[i-1].getMatricula()) {
                return false;
            }
        }
        return true;
    }
    
    /**
     * Classe para armazenar resultados da busca
     */
    class ResultadoBusca {
        public Estudante estudante;
        public int indice;
        public int comparacoes;
        public String tipoBusca;
        
        public ResultadoBusca(Estudante estudante, int indice, int comparacoes, String tipoBusca) {
            this.estudante = estudante;
            this.indice = indice;
            this.comparacoes = comparacoes;
            this.tipoBusca = tipoBusca;
        }
        
        public void exibirResultado() {
            if (estudante != null) {
                System.out.println("\n✓ BUSCA " + tipoBusca + " - ENCONTRADO!");
                System.out.println("Estudante: " + estudante);
                System.out.println("Índice: " + indice);
                System.out.println("Comparações realizadas: " + comparacoes);
            } else {
                System.out.println("\n✗ BUSCA " + tipoBusca + " - NÃO ENCONTRADO!");
                System.out.println("Matrícula não encontrada no array.");
                System.out.println("Comparações realizadas: " + comparacoes);
            }
        }
    }
    
    /**
     * Sistema interativo
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Sistema sistema = new Sistema(100);
        
        // Adiciona alguns estudantes de exemplo
        sistema.adicionarEstudante(102, "Ana Silva", 8.5);
        sistema.adicionarEstudante(105, "Carlos Souza", 7.8);
        sistema.adicionarEstudante(98, "Mariana Lima", 9.2);
        sistema.adicionarEstudante(115, "Pedro Santos", 6.9);
        sistema.adicionarEstudante(88, "Julia Costa", 8.1);
        
        while (true) {
            System.out.println("\n=== SISTEMA DE BUSCA DE ESTUDANTES ===");
            System.out.println("1. Ordenar estudantes por matrícula (Quicksort)");
            System.out.println("2. Buscar estudante (Iterativa)");
            System.out.println("3. Buscar estudante (Recursiva)");
            System.out.println("4. Inserir estudante mantendo ordenação");
            System.out.println("5. Mostrar todos os estudantes");
            System.out.println("6. Verificar se array está ordenado");
            System.out.println("7. Executar teste de performance");
            System.out.println("8. Sair");
            System.out.print("Escolha uma opção: ");
            
            String opcao = scanner.nextLine();
            
            switch (opcao) {
                case "1":
                    sistema.ordenarPorMatricula();
                    sistema.mostrarEstudantes();
                    break;
                    
                case "2":
                    if (!sistema.estaOrdenado()) {
                        System.out.println("AVISO: Array não está ordenado! Resultados podem ser incorretos.");
                    }
                    System.out.print("Digite a matrícula para busca iterativa: ");
                    int matriculaIter = Integer.parseInt(scanner.nextLine());
                    sistema.buscaBinariaIterativa(matriculaIter).exibirResultado();
                    break;
                    
                case "3":
                    if (!sistema.estaOrdenado()) {
                        System.out.println("AVISO: Array não está ordenado! Resultados podem ser incorretos.");
                    }
                    System.out.print("Digite a matrícula para busca recursiva: ");
                    int matriculaRec = Integer.parseInt(scanner.nextLine());
                    sistema.buscaBinariaRecursiva(matriculaRec).exibirResultado();
                    break;
                    
                case "4":
                    System.out.print("Digite a matrícula: ");
                    int matricula = Integer.parseInt(scanner.nextLine());
                    System.out.print("Digite o nome: ");
                    String nome = scanner.nextLine();
                    System.out.print("Digite a nota: ");
                    double nota = Double.parseDouble(scanner.nextLine());
                    sistema.inserirOrdenado(matricula, nome, nota);
                    break;
                    
                case "5":
                    sistema.mostrarEstudantes();
                    break;
                    
                case "6":
                    System.out.println("Array ordenado: " + sistema.estaOrdenado());
                    break;
                    
                case "7":
                    executarTestePerformance();
                    break;
                    
                case "8":
                    System.out.println("Saindo do sistema...");
                    scanner.close();
                    return;
                    
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
    
    /**
     * Método para teste de performance
     */
    public static void executarTestePerformance() {
        System.out.println("\n=== TESTE DE PERFORMANCE ===");
        
        Sistema teste = new Sistema(20);
        
        // Adiciona estudantes com matrículas aleatórias
        int[] matriculas = {45, 78, 12, 89, 34, 67, 23, 56, 90, 15, 
                          72, 38, 81, 29, 63, 17, 84, 51, 96, 42};
        String[] nomes = {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J",
                         "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T"};
        
        for (int i = 0; i < 10; i++) {
            teste.adicionarEstudante(matriculas[i], nomes[i], 7.5 + i * 0.2);
        }
        
        System.out.println("Array original (desordenado):");
        teste.mostrarEstudantes();
        
        // Ordena o array
        teste.ordenarPorMatricula();
        
        // Testa buscas
        System.out.println("Testando busca pela matrícula 34:");
        teste.buscaBinariaIterativa(34).exibirResultado();
        teste.buscaBinariaRecursiva(34).exibirResultado();
        
        System.out.println("\nTestando busca por matrícula inexistente (100):");
        teste.buscaBinariaIterativa(100).exibirResultado();
        teste.buscaBinariaRecursiva(100).exibirResultado();
        
        System.out.println("\nTestando posição de inserção para matrícula 50:");
        int posicao = teste.encontrarPosicaoInsercao(50);
        System.out.println("Posição ideal para inserção: " + posicao);
    }
}