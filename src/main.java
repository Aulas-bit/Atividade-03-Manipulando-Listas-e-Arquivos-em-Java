import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class main {

	static final String ARQUIVO = "Atividade.txt";

	public static void main(String[] args) {

		Scanner s = new Scanner(System.in);
		ArrayList<String> listaNome = new ArrayList<>();

		
		carregarArquivo(listaNome);

		int opcao;

		do {
			System.out.println("1 - Listar nomes");
			System.out.println("2 - Adicionar nome");
			System.out.println("3 - Consultar nome");
			System.out.println("4 - Alterar nome");
			System.out.println("5 - Remover nome");
			System.out.println("0 - Sair");
			System.out.print("Escolha: ");

			opcao = s.nextInt();
			s.nextLine();

			switch (opcao) {

			case 1:
				listar(listaNome);
				break;

			case 2:
				System.out.print("Digite o nome: ");
				String novoNome = s.nextLine();
				listaNome.add(novoNome);
				salvarArquivo(listaNome);
				System.out.println("Nome adicionado!");
				break;

			case 3:
				consultar(s, listaNome);
				break;

			case 4:
				alterar(s, listaNome);
				salvarArquivo(listaNome);
				break;

			case 5:
				remover(s, listaNome);
				salvarArquivo(listaNome);
				break;

			case 0:
				System.out.println("saindo");
				break;

			default:
				System.out.println("Algo deu errado");
			}

		} while (opcao != 0);

		s.close();
	}


	public static void carregarArquivo(ArrayList<String> listaNome) {

		try {
			File arquivo = new File(ARQUIVO);

			
			if (!arquivo.exists()) {
				arquivo.createNewFile();
				System.out.println("Arquivo criado!");
			}

			Scanner leitorArquivo = new Scanner(arquivo);

			while (leitorArquivo.hasNextLine()) {
				listaNome.add(leitorArquivo.nextLine());
			}

			leitorArquivo.close();

		} catch (IOException e) {
			System.out.println("Erro ao ler arquivo.");
		}
	}

	
	public static void salvarArquivo(ArrayList<String> listaNome) {

		try {
			FileWriter escritor = new FileWriter(ARQUIVO);

			for (String nome : listaNome) {
				escritor.write(nome + "\n");
			}

			escritor.close();

		} catch (IOException e) {
			System.out.println("Erro ao salvar arquivo.");
		}
	}


	public static void listar(ArrayList<String> listaNome) {

		if (listaNome.isEmpty()) {
			System.out.println("Lista vazia.");
			return;
		}

		System.out.println("NOMES");
		for (int i = 0; i < listaNome.size(); i++) {
			System.out.println(i + " - " + listaNome.get(i));
		}
	}


	public static void consultar(Scanner s, ArrayList<String> listaNome) {

		System.out.print("Digite o nome para buscar: ");
		String busca = s.nextLine();

		if (listaNome.contains(busca)) {
			System.out.println("✅ Nome encontrado!");
		} else {
			System.out.println("❌ Nome não encontrado.");
		}
	}


	public static void alterar(Scanner s, ArrayList<String> listaNome) {

		System.out.print("Nome a alterar: ");
		String antigo = s.nextLine();

		int indice = listaNome.indexOf(antigo);

		if (indice == -1) {
			System.out.println("Nome não encontrado.");
			return;
		}

		System.out.print("Novo nome: ");
		String novo = s.nextLine();

		listaNome.set(indice, novo);

		System.out.println("Nome alterado com sucesso!");
	}

	
	public static void remover(Scanner s, ArrayList<String> listaNome) {

		System.out.print("Nome para remover: ");
		String nome = s.nextLine();

		if (listaNome.remove(nome)) {
			System.out.println("Nome removido!");
		} else {
			System.out.println("Nome não encontrado.");
		}
	}
}
