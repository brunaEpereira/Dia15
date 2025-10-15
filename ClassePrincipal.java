package relacaoClasse.agregacao;

public class ClassePrincipal {
	 public static void main(String[] args) {

	        Motor motor = new Motor("V8");
	        Carro carro = new Carro("Mustang", motor);

	        System.out.println("Carro é: " + carro.getModelo() + 
	                           "\nMotor: " + motor.getTipo());
	    }

}
