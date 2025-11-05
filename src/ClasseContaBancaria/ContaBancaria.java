package ClasseContaBancaria;

import java.util.Scanner;

public class ContaBancaria {
	private int numeroDaConta;
	private String nomeTitularDaConta;
	private double saldoDaConta;
	
	Scanner sc = new Scanner(System.in);
	
	public double getSaldoDaConta() {
		return saldoDaConta;
	}

	public int getNumeroDaConta() {
		return numeroDaConta;
	}
	
	public String getNomeTitularDaConta() {
		return nomeTitularDaConta;
	}
	
	public void setNomeTitularDaConta(String nomeTitularDaConta) {
		this.nomeTitularDaConta = nomeTitularDaConta;
	}
	
	public void setNumeroDaConta(int numeroDaConta) {
		this.numeroDaConta = numeroDaConta;
	}

	public void DepositoInicial() {
		char resposta;
		double depositoInicial;
		System.out.print("Vai realizar um depósito inicial(s/n) ? ");
		resposta = sc.next().charAt(0);
		while (resposta != 's' && resposta != 'n') {
			System.out.print("Digite :(s/n): ");
			resposta = sc.next().charAt(0);
			
		}
		if (resposta == 's') {
			System.out.print("Digite o valor do depósito inicial R$: ");
			depositoInicial = sc.nextDouble();
			this.saldoDaConta = depositoInicial;
		}
		else if (resposta == 'n') {
			System.out.print("Sem valor de depósito inicial. \n");
		}
	}
	
	public void Deposito(double valorDeposito) {
		double novoSaldo = getSaldoDaConta() + valorDeposito;
		this.saldoDaConta = novoSaldo;
	}
	
	public void Saque(double valorSaque) {
		double novoSaldo = getSaldoDaConta() - valorSaque - 5.0;
		this.saldoDaConta = novoSaldo;
	}

	@Override
	public String toString() {
		return "Número da conta: " + getNumeroDaConta() + 
				", " + "Usuário: " + getNomeTitularDaConta() + 
				", " + "Saldo da conta R$: " + getSaldoDaConta();
	}
	
	
	
}
