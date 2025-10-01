package encapsulamentoBanco;

public class ContaBancaria {
//	ATRIBUTO PRIVADO
	private double saldo;

//CONSTRUTOR PARA INICIALIZAR O SALDO
	public ContaBancaria(double saldoInicial) {
		if (saldoInicial >= 0) {
			this.saldo = saldoInicial;
		} else {
			this.saldo = 0;
		}
	}

//	GETTER PARA O SALDO
	public double getSaldo() {
		return saldo;
	}

//	MÉTODO PARA DEPOSITAR DINHEIRO (SÓ ACEITA VALORES POSITIVOS)
	public void depositar(double valor) {
		if (valor > 0) {
			saldo += valor;
		} else {
			System.out.println("Valor do depósito inválido!");
		}
	}

//	MÉTODO PARA SACAR DINHEIRO (NÃO PODE SACAR MAIS DO QUE O SALDO)
	public void sacar(double valor) {
		if (valor > 0 && valor <= saldo) {
			saldo -= valor;
		} else {
			System.out.println("Saque inválido! Verifique o valor.");
		}
	}
}