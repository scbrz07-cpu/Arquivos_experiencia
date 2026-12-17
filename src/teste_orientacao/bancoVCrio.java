package teste_orientacao;
import java.util.Scanner;
class conta{
	 private String titular;
	    private double saldo = 0.0;
	    
	    
	    public conta(String titular, double saldo){
	        this.titular = titular;
	        this.saldo = saldo;
	    }
	    public void deposito(double valorM){
	        if(valorM>0.0){
	            saldo+=valorM;
	        }
	    }
	    public void sacar(double valorM){
	        if(saldo>=valorM){
	            saldo-=valorM;
	            valorM = saldo;
	        }
	    }
	    public void exibir() {
	    	System.out.println(titular);
	    	System.out.println(saldo);
	    	
	    }
}
public class bancoVCrio {

	public static void main(String[] args) {
		 Scanner leia  = new Scanner(System.in);
		    int opcao = 0;
		    
			System.out.printf("Digite nome tirular:");
			String nomeDigitado  = leia.nextLine();
			
			System.out.printf("Digite saldo inicial:");
			double valorSaldo = leia.nextDouble();
			
			conta minhaConta = new conta(nomeDigitado,valorSaldo);
			
			while(opcao != 4){
			 	System.out.printf("Oque voce deseja fazer? \n \\ 1 para depositos. \n \\ 2 para sacar. \n \\ 3 para verificar seu saldo atual. \n \\ 4 para sair.  ");   
		        opcao = leia.nextInt();
		        if(opcao == 1){
		            System.out.printf("o valor do deposito:");
		            double val = leia.nextDouble();
		            minhaConta.deposito(val);
		        }
		        else if(opcao == 2){
		            System.out.printf("Digite valor do saque:");
		            double val2 = leia.nextDouble();
		            minhaConta.sacar(val2);
		        }
		        else if(opcao == 3){
		        	minhaConta.exibir();
		        }
		        else {
		        	break;
		        }
			}
			
			

	}

}
