
package teste_orientacao;

import java.util.Scanner;

class carros {
	private String modelo;
	private double valorDiaria;
	private boolean alugado = false;
	private double ValorD;
	private int dias;

	public carros(String modelo, double valorDiaria, int dias) {
		this.modelo = modelo;
		this.valorDiaria = valorDiaria;
		this.dias = dias;
	}
	public void Resumo() {
		System.out.printf("\nCarro: %s | Alugado: %b | Valor Total (%d dias): R$ %.2f\n\n", modelo, alugado, dias, ValorD);
	}

	public void alugar() {
		alugado = true;
	}

	public void TDiaria() {
		ValorD = dias * valorDiaria;
	}

	public void Devolver() {
		alugado = false;
	}

}

public class Aluguel_Carros {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		int i = 0;
		int dias = 0;
		String modelo = "";
		double valorDiaria = 0.0;
		double valorD = 0.0;
		
		carros meuCarro = null; //muito importante na parte dos if e else if pois deixa o espaço reservado e vazio.
		while (i != 3) {

			System.out.printf("\"1 - Alugar um carro\\n2 - Devolver o carro\\n3 - Sair\\nEscolha: ");
			i = leia.nextInt();
	        leia.nextLine();
	        
			if (i == 1) {
				System.out.printf("Digite o modelo do carro:");
				modelo = leia.nextLine();
				
				System.out.printf("Quantidade de dias:");
				dias = leia.nextInt();
				leia.nextLine();
				
				System.out.printf("Digite o valor da diaria:");
				valorDiaria = leia.nextDouble();
				
			 meuCarro = new carros(modelo, valorDiaria, dias);
				
				meuCarro.alugar();
				meuCarro.TDiaria();
				meuCarro.Resumo();
				

			} else if (i == 2) {
             if(meuCarro != null) { //aqui a importancia dita antes
            	 meuCarro.Devolver();
            	 System.out.printf("\nSeu carro foi devolvido.");
            	 meuCarro.Resumo();
             }
             else {
            	 System.out.printf("Nenhum carro foi alugado ainda.\n");
             }
				
			}
		}
		leia.close();
	}

}
