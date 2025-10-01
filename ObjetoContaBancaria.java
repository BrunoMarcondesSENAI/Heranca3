package encapsulamentoBanco;

import java.util.Scanner;

public class ObjetoContaBancaria {

	public static void main(String[] args) {

		Scanner ler = new Scanner(System.in);

		ContaBancaria conta = new ContaBancaria(100000.00);

//		SALDO INICIAL
		System.out.println("Seu saldo está em: " + conta.getSaldo());

//		DEPÓSITOS
		System.out.println("Quanto você quer depositar?");
		int deposito = ler.nextInt();
		conta.depositar(deposito);

//		MOSTRAR SALDO APÓS 2 DEPÓSITOS
		System.out.println("Seu saldo agora está em: " + conta.getSaldo());

//		SAQUE
		System.out.println("Quanto você quer sacar?");
		int saque = ler.nextInt();
		conta.sacar(saque);

//		MOSTRAR APÓS SAQUE
		System.out.println("Seu saldo agora está em: " + conta.getSaldo());
		
		ler.close();
	}

}