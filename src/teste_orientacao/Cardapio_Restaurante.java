package teste_orientacao;
import java.util.ArrayList;
import java.util.Scanner;

class itemCardapio{
	private String nome;
	private double precoBase;
	
	public itemCardapio(String nome,double precBase) {
		this.nome = nome;
		this.precoBase = precoBase;
	}
	public String getNome() {
		return nome;
	}
	public double getPrecoBase() {
		return precoBase;
	}
	public double calcularPrecoFinal() {
	    return this.precoBase;
	}
    public void exibirItem() {
    	System.out.printf("Item: %s || Valor total: R$ %.2f ",getNome(),calcularPrecoFinal());
    }
}
class prato extends itemCardapio{
	private double taxa;
	
	public prato(String nome,double precoBase,double taxa) {
	 super(nome,precoBase);
	 this.taxa = taxa;
	}
	@Override
	public double calcularPrecoFinal() {
		return getPrecoBase() + this.taxa; 
	}
}
class bebida extends itemCardapio{
	private int tamanhoMl;
	
	public bebida(String nome,double precoBase) {
		super(nome,precoBase);
		this.tamanhoMl = tamanhoMl;
	}
	@Override
	public double calcularPrecoFinal() {
		if(tamanhoMl >= 500) {
			return getPrecoBase()+3.50;
		}
		else {
			return getPrecoBase();
		}
	}
}

class pedido{
	private int numeroMesa;
	private ArrayList<itemCardapio> itens;
	
	public pedido(int numeroMesa) {
		this.numeroMesa = numeroMesa;
		this.itens = new ArrayList<>();
	}
	public void adicionarItem(itemCardapio Item) {
		this.itens.add(Item);
	}
	public double calcularTotalPedido() {
		double total = 0.0;
		for (int i = 0; i < this.itens.size(); i++) {
	        total += this.itens.get(i).calcularPrecoFinal();
	    }
		return total;
	}
	public void fecharConta() {
		System.out.println(" ** Comanda da mesa "+ this.numeroMesa + "**");
		
		for(itemCardapio item : this.itens) {
			item.exibirItem();
		}
		
		System.out.printf("--- Total a pagar: R$ %.2f --- %n",calcularTotalPedido());
	}
}
public class Cardapio_Restaurante {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		
		int contador = 0;

		while(contador != 3) {
			System.out.printf("%n---Menu do restaurante --- %n");
			System.out.printf("**Digite 1 para adicionar um prato **");
			System.out.printf("**Digite 2 para adicionar uma bebida **");
			System.out.printf("**Digite 3 para sair **");
			contador = leia.nextInt();
			
			//adiciona os outros tmb.
			
		}

	}

}
