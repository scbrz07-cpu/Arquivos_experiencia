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
	
	public static class mago extends personagem{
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
	
	public static class guerreiro extends personagem{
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
<<<<<<< HEAD
		
=======
>>>>>>> branch 'master' of https://github.com/scbrz07-cpu/Arquivos_experiencia.git
		Arma espada = new Arma("Espada longa", 15.00);
		Arma cajado = new Arma("Cajado Arcano",12.00);
		personagem.guerreiro G1 = new personagem.guerreiro("Ergon",espada,120.00,5.00);
		personagem.mago G2 = new personagem.mago("Mestre dos Magos",cajado,90.00,15.00);
		
		while(G1.estarVivo() && G2.estarVivo()) {
			G1.atacar(G2);
			
			if(G2.estarVivo()) {
				G2.atacar(G1);
			}
			System.out.printf(" --------------------------- ");
		}
        if(G1.estarVivo()) {
        	System.out.printf("O campeao do embate foi o %s (com %.2f pontos de vida) , que usou a arma %s em seu combate com %s ",G1.getNomeP() , G1.getPontosVida(),G1.getArma() , G2.getNomeP());
        }
        else {
        	System.out.printf("O campeao do embate foi o %s (com %.2f pontos de vida) , que usou a arma %s em seu combate com %s ",G2.getNomeP() , G2.getPontosVida(),G2.getArma() , G1.getNomeP());       
        	}
	}

}
