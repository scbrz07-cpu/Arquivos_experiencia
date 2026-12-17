package teste_orientacao;
import java.util.Scanner;
class Arma{
	
	private String nome;
	private double danoBase;
	
	public Arma(String nome,double danoBase) {
		this.nome = nome;
		this.danoBase = danoBase;
	}
	public String getNome() {
		return nome;
	}
	public double getDanoBase() {
		return danoBase;
	}
	
}
abstract class personagem{
	private String nomeP;
	private double pontosVida;
	private Arma arma;
	
	public personagem(String nomeP,Arma arma,double pontosVida) {
		this.nomeP = nomeP;
		this.pontosVida = pontosVida;
		this.arma = arma;
		
	}
	public String getNomeP() {
		return nomeP;
	}
	public Arma getArma() {
		return arma;
	}
	public double getPontosVida() {
		return pontosVida;
	}
	public boolean estarVivo() {
		return this.pontosVida > 0;
	}
	public void receberDano(double dano) {
		 this.pontosVida -= dano;
		
		if(this.pontosVida < 0) {
			this.pontosVida = 0;
		}
	}
	public abstract void atacar(personagem Alvo);
	
	class mago extends personagem{
		private double mana;
		
		public mago(String nomeP,Arma arma,double pontosVida,double mana) {
			super(nomeP,arma,pontosVida);
			this.mana = mana;
		}
	@Override	
		public void atacar(personagem Alvo) {
			if(this.mana >= 10) {
				this.mana -= 10;
				double danoTotal = getArma().getDanoBase() * 2;
				Alvo.receberDano(danoTotal);
				System.out.println(getNomeP() + " lançou uma magia com " + getArma().getNome() + " e causou " + danoTotal + " de dano!");
			}
			else { 
				double danoTotal = getArma().getDanoBase();
				Alvo.receberDano(danoTotal);
				System.out.println(getNomeP() + " está sem mana! Atacou fisicamente causando " + danoTotal + " de dano.");			}
		}
	}
	
	class guerreiro extends personagem{
		private double forcaExtra;
		public guerreiro(String nomeP,Arma arma,double pontosVida,double forcaExtra) {
			super(nomeP,arma,pontosVida);
			this.forcaExtra = forcaExtra;
		}
		@Override
		public void atacar(personagem Alvo) {
			double danoTotal = getArma().getDanoBase()+forcaExtra;
			Alvo.receberDano(danoTotal);
			System.out.println(getNomeP() + "Desferiu o ataque com sucesso!! Atacou fisicamente causando"+ danoTotal +"de dano");
		}
	}
	
	
}
public class Simulado_Combate {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		//estudar os dois mains terça // 

	}

}
