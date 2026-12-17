package teste_orientacao;

import java.util.Scanner;
import java.util.ArrayList;

class Livro {
	private String titulo;
	private String autor;
	private boolean disponivel = true;

	public Livro(String titulo, String autor) {
		this.titulo = titulo;
		this.autor = autor;
	}

	public String getTitulo() {
		return titulo;
	}

	public String getAutor() {
		return autor;
	}

	public boolean isDisponivel() {
		return disponivel;
	}

	public void Emprestimo() {
		if (disponivel) {
			disponivel = false;
			System.out.printf("Sucesso!! Emprestimo realizado.");
		} else {
			System.out.printf("O livro ja foi emprestado.");
		}

	}

	public void devolver() {
		if (!disponivel) {
			disponivel = true;
			System.out.printf("Livro devolvido com sucesso.");
		} else {
			System.out.printf("Erro!!Livro ja devolvido.");
		}
	}

	public void exibirDetalhes() {
		System.out.printf("Título: %s || Autor: %s || Disponibilidade: %b \n ", titulo, autor, disponivel);
	}

}

class livroFisico extends Livro {
	private int numeroPaginas;

	public livroFisico(String titulo, String autor, int numeroPaginas) {
		super(titulo, autor);
		this.numeroPaginas = numeroPaginas;
	}

	@Override
	public void exibirDetalhes() {
		super.exibirDetalhes();
		System.out.printf("|| Numero de paginas: %d \n ", numeroPaginas);
	}

}

class eBook extends Livro {
	private double tamanhoMB;

	public eBook(String autor, String titulo, double tamanhoMB) {
		super(titulo, autor);
		this.tamanhoMB = tamanhoMB;
	}

	@Override
	public void Emprestimo() {
		System.out.printf("Dowload do E-BOOK liberado.");
	}

	@Override
	public void exibirDetalhes() {
		super.exibirDetalhes();
		System.out.printf("|| Tamanho do arquivo: %f MB \n ", tamanhoMB);
	}

}

public class Biblioteca_Digital {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		ArrayList<Livro> catalogo = new ArrayList<>();

		int menu = 0;
		while (menu != 4) {
			System.out.printf("Digite 1 para cadastrar um livro físico || 2 para cadastrar um Ebook || 3 para listar todos os livros do catálogo || 4 para sair para proximas opçoes.");
			menu = leia.nextInt();
			leia.nextLine();
			
			if (menu == 1) {
				
				System.out.printf(" ||Digite o autor do livro:");
				String autor = leia.nextLine();
				System.out.printf(" ||Digite o título do livro:");
				String titulo = leia.nextLine();
				System.out.printf(" ||Digite o numero de páginas do livro:");
				int numeroPaginas = leia.nextInt();
				leia.nextLine();
				
				livroFisico meuLivro = new livroFisico(titulo,autor,numeroPaginas);
				
            catalogo.add(meuLivro);
            System.out.printf("Sucesso!!Seu livro foi cadastrado.");
            
			}
			else if(menu == 2) {
				System.out.printf(" ||Digite o autor do livro:");
				String autorE = leia.nextLine();
				System.out.printf(" ||Digite o título do livro:");
				String tituloE = leia.nextLine();
				System.out.printf(" ||Digite o numero de páginas do livro:");
				double MBnecessarios = leia.nextDouble();
				leia.nextLine();
				
				eBook meuEbook = new eBook(tituloE,autorE,MBnecessarios);
				catalogo.add(meuEbook);
				System.out.printf("Seu Ebook digital foi cadastrado com sucesso!!");
			}
			else if(menu == 3) {
				if(catalogo.isEmpty()) {
					System.out.printf("\n **Atualmente a sua lista se encontra vazia.**");
				}
				else {
					System.out.printf("\n --- CATÁLOGO DE LIVROS ---  ");
					for(int i = 0;i<catalogo.size();i++) {
						catalogo.get(i).exibirDetalhes();
				}
				
				}
				
			}
		}
	}

	


}
