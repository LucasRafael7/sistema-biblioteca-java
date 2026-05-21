import java.util.ArrayList;
import java.util.Scanner;

public class Biblioteca {

    // Arrays sincronizados
    static ArrayList<String> arrayTitulos = new ArrayList<>();
    static ArrayList<String> arrayAutores = new ArrayList<>();
    static ArrayList<String> arrayStatus = new ArrayList<>();
    static ArrayList<String> arrayLocatarios = new ArrayList<>();
    static ArrayList<Integer> arrayPrazos = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {

            System.out.println("\n===== SISTEMA DE BIBLIOTECA =====");
            System.out.println("1 - Adicionar Livro");
            System.out.println("2 - Pesquisar Livro");
            System.out.println("3 - Realizar Empréstimo");
            System.out.println("4 - Realizar Devolução");
            System.out.println("5 - Listar Livros");
            System.out.println("6 - Excluir Livro");
            System.out.println("0 - Sair");

            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {

                case 1:
                    adicionarLivro(scanner);
                    break;
                case 2:
                    pesquisarLivro(scanner);
                    break;
                case 3:
                    realizarEmprestimo(scanner);
                    break;
                case 4:
                    realizarDevolucao(scanner);
                    break;
                case 5:
                    listarLivros(scanner);
                    break;
                case 6:
                    excluirLivro(scanner);
                    break;
                case 0:
                    System.out.println("Sistema encerrado.");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } while (opcao != 0);

        scanner.close();
    }

    // Adicionar livro

    public static void adicionarLivro(Scanner scanner) {

        String titulo = "";
        String autor = "";

        while (titulo.isEmpty()) {

            System.out.print("Informe o título do livro: ");
            titulo = scanner.nextLine().trim();

            if (titulo.isEmpty()) {
                System.out.println("Por favor, preencha todos os campos obrigatórios.");
            }
        }

        if (tituloJaCadastrado(titulo)) {
            System.out.println("Já existe um livro com esse título.");
            return;
        }

        while (autor.isEmpty()) {

            System.out.print("Informe o autor do livro: ");
            autor = scanner.nextLine().trim();

            if (autor.isEmpty()) {
                System.out.println("Por favor, preencha todos os campos obrigatórios.");
            }
        }

        arrayTitulos.add(titulo);
        arrayAutores.add(autor);
        arrayStatus.add("Disponível");
        arrayLocatarios.add("");
        arrayPrazos.add(0);

        System.out.println("Livro adicionado com sucesso!");
    }

    // Pesquisar livro

    public static void pesquisarLivro(Scanner scanner) {

        System.out.print("Digite o título do livro: ");
        String pesquisa = scanner.nextLine();

        boolean encontrado = false;

        for (int i = 0; i < arrayTitulos.size(); i++) {

            if (arrayTitulos.get(i).equalsIgnoreCase(pesquisa)) {

                System.out.println("\nLivro encontrado:");
                System.out.println("Título: " + arrayTitulos.get(i));
                System.out.println("Autor: " + arrayAutores.get(i));
                System.out.println("Status: " + arrayStatus.get(i));

                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("Livro não encontrado.");
        }
    }

    // Realizar empréstimo

    public static void realizarEmprestimo(Scanner scanner) {

        System.out.print("Digite o título do livro: ");
        String titulo = scanner.nextLine();

        int indice = -1;

        for (int i = 0; i < arrayTitulos.size(); i++) {

            if (arrayTitulos.get(i).equalsIgnoreCase(titulo)) {
                indice = i;
                break;
            }
        }

        if (indice == -1) {
            System.out.println("Livro não encontrado.");
            return;
        }

        if (arrayStatus.get(indice).equalsIgnoreCase("Emprestado")) {
            System.out.println("Livro já emprestado.");
            return;
        }

        System.out.print("Digite o nome do usuário: ");
        String usuario = scanner.nextLine();

        int contador = 0;

        for (String nome : arrayLocatarios) {

            if (nome.equalsIgnoreCase(usuario)) {
                contador++;
            }
        }

        if (contador >= 3) {
            System.out.println("Usuário atingiu o limite de 3 livros.");
            return;
        }

        arrayStatus.set(indice, "Emprestado");
        arrayLocatarios.set(indice, usuario);
        arrayPrazos.set(indice, 7);

        System.out.println("Empréstimo realizado com sucesso!");
    }

    // Realizar devolução

    public static void realizarDevolucao(Scanner scanner) {

        System.out.print("Digite o título do livro: ");
        String titulo = scanner.nextLine();

        int indice = -1;

        for (int i = 0; i < arrayTitulos.size(); i++) {

            if (arrayTitulos.get(i).equalsIgnoreCase(titulo)) {
                indice = i;
                break;
            }
        }

        if (indice == -1) {
            System.out.println("Livro não encontrado.");
            return;
        }

        System.out.print("Quantos dias se passaram desde o empréstimo? ");
        int dias = scanner.nextInt();
        scanner.nextLine();

        int prazo = arrayPrazos.get(indice);

        if (dias > prazo) {

            double multa = (dias - prazo) * 2.0;

            System.out.println("Multa: R$ " + multa);
        }

        arrayStatus.set(indice, "Disponível");
        arrayLocatarios.set(indice, "");
        arrayPrazos.set(indice, 0);

        System.out.println("Livro devolvido com sucesso!");
    }

    // Listar livros

    public static void listarLivros(Scanner scanner) {

        if (arrayTitulos.isEmpty()) {
            System.out.println("Nenhum livro cadastrado.");
            return;
        }

        System.out.println("\n1 - Todos");
        System.out.println("2 - Disponíveis");
        System.out.println("3 - Por Autor");

        System.out.print("Escolha: ");
        int filtro = scanner.nextInt();
        scanner.nextLine();

        if (filtro == 1) {

            for (int i = 0; i < arrayTitulos.size(); i++) {

                System.out.println("\nID: " + (i + 1));
                System.out.println("Título: " + arrayTitulos.get(i));
                System.out.println("Autor: " + arrayAutores.get(i));
                System.out.println("Status: " + arrayStatus.get(i));
            }

        } else if (filtro == 2) {

            for (int i = 0; i < arrayTitulos.size(); i++) {

                if (arrayStatus.get(i).equalsIgnoreCase("Disponível")) {

                    System.out.println("\nID: " + (i + 1));
                    System.out.println("Título: " + arrayTitulos.get(i));
                    System.out.println("Autor: " + arrayAutores.get(i));
                    System.out.println("Status: " + arrayStatus.get(i));
                }
            }

        } else if (filtro == 3) {

            System.out.print("Digite o nome do autor: ");
            String autor = scanner.nextLine();

            for (int i = 0; i < arrayTitulos.size(); i++) {

                if (arrayAutores.get(i).equalsIgnoreCase(autor)) {

                    System.out.println("\nID: " + (i + 1));
                    System.out.println("Título: " + arrayTitulos.get(i));
                    System.out.println("Autor: " + arrayAutores.get(i));
                    System.out.println("Status: " + arrayStatus.get(i));
                }
            }
        }
    }

    // Excluir livro

    public static void excluirLivro(Scanner scanner) {

        System.out.print("Digite o título do livro: ");
        String titulo = scanner.nextLine();

        int indice = -1;

        for (int i = 0; i < arrayTitulos.size(); i++) {

            if (arrayTitulos.get(i).equalsIgnoreCase(titulo)) {
                indice = i;
                break;
            }
        }

        if (indice == -1) {
            System.out.println("Livro não encontrado.");
            return;
        }

        if (arrayStatus.get(indice).equalsIgnoreCase("Emprestado")) {

            System.out.println("Não é possível excluir um livro emprestado.");
            return;
        }

        arrayTitulos.remove(indice);
        arrayAutores.remove(indice);
        arrayStatus.remove(indice);
        arrayLocatarios.remove(indice);
        arrayPrazos.remove(indice);

        System.out.println("Livro excluído com sucesso!");
    }

    // Verificar

    public static boolean tituloJaCadastrado(String titulo) {

        for (String t : arrayTitulos) {

            if (t.equalsIgnoreCase(titulo)) {
                return true;
            }
        }

        return false;
    }
}