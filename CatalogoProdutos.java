import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

class Produto {
    private int codigo;
    private String nome;
    
    public Produto(int codigo, String nome) {
        this.codigo = codigo;
        this.nome = nome;
    }
    
    public int getCodigo() {
        return codigo;
    }
    
    public String getNome() {
        return nome;
    }
    
    @Override
    public String toString() {
        return "Código: " + codigo + ", Nome: " + nome;
    }
}

class No {
    public Produto produto;
    public No esquerda;
    public No direita;
    
    public No(Produto produto) {
        this.produto = produto;
        this.esquerda = null;
        this.direita = null;
    }
}

public class CatalogoProdutos {
    private No raiz;
    
    public CatalogoProdutos() {
        this.raiz = null;
    }
    
    /**
     * Insere um produto no catálogo mantendo a ordem pelo código
     */
    public void inserir(int codigo, String nome) {
        Produto novoProduto = new Produto(codigo, nome);
        
        if (raiz == null) {
            raiz = new No(novoProduto);
        } else {
            inserirRecursivo(raiz, novoProduto);
        }
    }
    
    /**
     * Método auxiliar recursivo para inserção
     */
    private void inserirRecursivo(No noAtual, Produto produto) {
        if (produto.getCodigo() < noAtual.produto.getCodigo()) {
            if (noAtual.esquerda == null) {
                noAtual.esquerda = new No(produto);
            } else {
                inserirRecursivo(noAtual.esquerda, produto);
            }
        } else if (produto.getCodigo() > noAtual.produto.getCodigo()) {
            if (noAtual.direita == null) {
                noAtual.direita = new No(produto);
            } else {
                inserirRecursivo(noAtual.direita, produto);
            }
        } else {
            // Código já existe - podemos atualizar ou ignorar
            System.out.println("Produto com código " + produto.getCodigo() + " já existe!");
        }
    }
    
    /**
     * Busca um produto pelo código
     */
    public Produto buscar(int codigo) {
        return buscarRecursivo(raiz, codigo);
    }
    
    /**
     * Método auxiliar recursivo para busca
     */
    private Produto buscarRecursivo(No noAtual, int codigo) {
        if (noAtual == null) {
            return null;
        }
        
        if (codigo == noAtual.produto.getCodigo()) {
            return noAtual.produto;
        } else if (codigo < noAtual.produto.getCodigo()) {
            return buscarRecursivo(noAtual.esquerda, codigo);
        } else {
            return buscarRecursivo(noAtual.direita, codigo);
        }
    }
    
    /**
     * Lista todos os produtos em ordem crescente de código
     */
    public List<Produto> listarEmOrdem() {
        List<Produto> produtos = new ArrayList<>();
        emOrdemRecursivo(raiz, produtos);
        return produtos;
    }
    
    /**
     * Método auxiliar para percurso em ordem
     */
    private void emOrdemRecursivo(No noAtual, List<Produto> lista) {
        if (noAtual != null) {
            emOrdemRecursivo(noAtual.esquerda, lista);
            lista.add(noAtual.produto);
            emOrdemRecursivo(noAtual.direita, lista);
        }
    }
    
    /**
     * Encontra o produto com o menor código
     */
    public Produto encontrarMenorCodigo() {
        if (raiz == null) {
            return null;
        }
        
        No noAtual = raiz;
        while (noAtual.esquerda != null) {
            noAtual = noAtual.esquerda;
        }
        
        return noAtual.produto;
    }
    
    /**
     * Encontra o produto com o maior código
     */
    public Produto encontrarMaiorCodigo() {
        if (raiz == null) {
            return null;
        }
        
        No noAtual = raiz;
        while (noAtual.direita != null) {
            noAtual = noAtual.direita;
        }
        
        return noAtual.produto;
    }
    
    /**
     * Exibe todos os produtos em ordem
     */
    public void mostrarCatalogo() {
        List<Produto> produtos = listarEmOrdem();
        if (produtos.isEmpty()) {
            System.out.println("Catálogo vazio!");
            return;
        }
        
        System.out.println("\n=== CATÁLOGO DE PRODUTOS ===");
        for (Produto produto : produtos) {
            System.out.println(produto);
        }
        System.out.println("=============================\n");
    }
    
    /**
     * Sistema interativo para teste
     */
    public static void main(String[] args) {
        CatalogoProdutos catalogo = new CatalogoProdutos();
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            System.out.println("\n=== SISTEMA DE CATÁLOGO DE PRODUTOS ===");
            System.out.println("1. Inserir produto");
            System.out.println("2. Buscar produto por código");
            System.out.println("3. Listar todos os produtos");
            System.out.println("4. Encontrar produto com menor código");
            System.out.println("5. Encontrar produto com maior código");
            System.out.println("6. Executar teste rápido");
            System.out.println("7. Sair");
            System.out.print("Escolha uma opção: ");
            
            String opcao = scanner.nextLine();
            
            switch (opcao) {
                case "1":
                    try {
                        System.out.print("Digite o código do produto: ");
                        int codigo = Integer.parseInt(scanner.nextLine());
                        System.out.print("Digite o nome do produto: ");
                        String nome = scanner.nextLine();
                        catalogo.inserir(codigo, nome);
                        System.out.println("Produto '" + nome + "' inserido com sucesso!");
                    } catch (NumberFormatException e) {
                        System.out.println("Erro: O código deve ser um número inteiro!");
                    }
                    break;
                    
                case "2":
                    try {
                        System.out.print("Digite o código para buscar: ");
                        int codigo = Integer.parseInt(scanner.nextLine());
                        Produto produto = catalogo.buscar(codigo);
                        if (produto != null) {
                            System.out.println("Produto encontrado: " + produto);
                        } else {
                            System.out.println("Produto não encontrado!");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Erro: O código deve ser um número inteiro!");
                    }
                    break;
                    
                case "3":
                    catalogo.mostrarCatalogo();
                    break;
                    
                case "4":
                    Produto menor = catalogo.encontrarMenorCodigo();
                    if (menor != null) {
                        System.out.println("Produto com menor código: " + menor);
                    } else {
                        System.out.println("Catálogo vazio!");
                    }
                    break;
                    
                case "5":
                    Produto maior = catalogo.encontrarMaiorCodigo();
                    if (maior != null) {
                        System.out.println("Produto com maior código: " + maior);
                    } else {
                        System.out.println("Catálogo vazio!");
                    }
                    break;
                    
                case "6":
                    executarTesteRapido();
                    break;
                    
                case "7":
                    System.out.println("Saindo do sistema...");
                    scanner.close();
                    return;
                    
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
    
    /**
     * Método para teste rápido do sistema
     */
    public static void executarTesteRapido() {
        System.out.println("\n=== EXECUTANDO TESTE RÁPIDO ===");
        CatalogoProdutos catalogoTeste = new CatalogoProdutos();
        
        // Inserindo alguns produtos
        Object[][] produtosTeste = {
            {105, "Notebook"},
            {52, "Mouse"},
            {200, "Teclado"},
            {30, "Monitor"},
            {150, "Headset"}
        };

        for (Object[] produto : produtosTeste) {
            catalogoTeste.inserir((int)produto[0], (String)produto[1]);
            System.out.println("Inserido: " + produto[1] + " (código: " + produto[0] + ")");
        }
        
        System.out.println("\n--- Listando em ordem ---");
        catalogoTeste.mostrarCatalogo();
        
        System.out.println("--- Buscando produtos ---");
        Produto produto1 = catalogoTeste.buscar(52);
        System.out.println("Busca por código 52: " + produto1);
        
        Produto produto2 = catalogoTeste.buscar(999);
        System.out.println("Busca por código 999: " + produto2);
        
        System.out.println("\n--- Produtos extremos ---");
        Produto menor = catalogoTeste.encontrarMenorCodigo();
        Produto maior = catalogoTeste.encontrarMaiorCodigo();
        System.out.println("Menor código: " + menor);
        System.out.println("Maior código: " + maior);
    }
}