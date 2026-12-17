package teste_orientacao;

import java.util.Scanner;

class produto {
	private String nome;
	private double valor;
	private int quantidade;

	public produto(String nome, double valor, int quantidade) {
		this.nome = nome;
		this.valor = valor;
		this.quantidade = quantidade;
	}

	public String getNome() {
		return nome;
	}

	public double getPreco() {
		return valor;
	}

	public int getQuantidade() {
		return quantidade;
	}

	public double setNovoP(double novoPreco) {
		if (novoPreco > 0) {
			this.valor = novoPreco;
		} else {
			System.out.printf("Valor Invalido.");
		}
		return valor;
	}

	public int novoPreco(int qnt) {
		if (qnt > 0) {
			quantidade += qnt;
		}
		return quantidade;
	}

	public int Vendas(int qnt) {
		if (qnt > 0 && this.quantidade >= qnt) {
			this.quantidade -= qnt;
		} else {
			System.out.printf("Estoque insuficiete!!");
		}
		return quantidade;
	}

	public double calcularTotalValor() {
		return this.valor * this.quantidade;
	}
}

class Eletronico extends produto {
	private int messesGarantia;

	public Eletronico(String nome, double valor, int quantidade, int messesGarantia) {
		super(nome, valor, quantidade);
		this.messesGarantia = messesGarantia;
	}

	@Override
	public double calcularTotalValor() {
		return super.calcularTotalValor() * 1.05;

	}

}

class Alimento extends produto {
	private String dataValidade;

	public Alimento(String nome, String dataValidade, double valor, int quantidade) {
		super(nome, valor, quantidade);
		this.dataValidade = dataValidade;
	}
	
   
	public void exibirValidade() {
		System.out.printf("Alimento: %s | Data de Validade: %s\n ", getNome(), this.dataValidade);
	}

}

public class Controle_Estoque {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		double carrinho = 0;
		int contador = 0;
		
		while (contador != 5) {
			System.out.printf("Digite 1 para Eletronico \n Digite 2 para Alimentos \n Digite 3 para outros \n Digite 4 para ver o valor total no carrinho \n Digite 5 para cancelar ");
			 contador = leia.nextInt();
			    leia.nextLine();
			if(contador == 1) {
				System.out.printf("Digite nome do eletronico:");
				String nomeDigitado = leia.nextLine();
				
				System.out.printf("Digite valor do eletronico:");
				double valorDigitado = leia.nextDouble();
				
				System.out.printf("Digite a quantidade do produto:");
				int quantidadeDigitada = leia.nextInt();
				
				System.out.printf("Digite os messes de garantia:");
				int messesGaarantia = leia.nextInt();
				leia.nextLine();
				
				Eletronico meuEletronico = new Eletronico(nomeDigitado,valorDigitado,quantidadeDigitada,messesGaarantia);
				
				System.out.printf("Valor total do produto %s : %f \n Messes de garantia: %d",nomeDigitado,meuEletronico.calcularTotalValor(),messesGaarantia);
				
				carrinho += meuEletronico.calcularTotalValor();
			}
			else if(contador == 2) {
				System.out.printf("Digite o nome do alimento: ");
				String nomeA = leia.nextLine();
				
				System.out.printf("Digite o valor do alimento: ");
				double valorA = leia.nextDouble();
				
				System.out.printf("Digite a quantidade do produto: ");
				int quantidadeA = leia.nextInt();
				
				leia.nextLine();
				System.out.printf("Digite a data de valiadade do produto:");
				String dataValidade = leia.nextLine();
				
				Alimento meuAlimento = new Alimento(nomeA,dataValidade,valorA,quantidadeA);
				
				meuAlimento.exibirValidade();
				System.out.printf("|Valor total: %f",meuAlimento.calcularTotalValor());
				
				carrinho += meuAlimento.calcularTotalValor();
			}
			
			else if(contador == 3) {
				
				System.out.printf("Digite o nome do produto: ");
				String nomeO = leia.nextLine();
				
				System.out.printf("Digite o valor do produto: ");
				double valorO = leia.nextDouble();
				
				System.out.printf("Digite a quantidade do produto: ");
				int quantidadeO = leia.nextInt();
				
				double valorTotal = valorO*quantidadeO;
				
			    System.out.printf("Valor total do produto %s : %f",nomeO,valorTotal);
			    
			    carrinho += valorTotal;
				
			}
			else if(contador == 4) {
				System.out.println("Total do carrinho:R$ "+carrinho %.2f);			                         
			}
		}
		//melhorias no geral,como adicionar ou vender//

	}

}
