package Aplicação;
import java.util.Locale;
import java.util.Scanner;

import ClasseContaBancaria.ContaBancaria;

public class Program {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		ContaBancaria c = new ContaBancaria();
		
		
		System.out.print("Digite o número da conta: " );
		int numeroDaConta = sc.nextInt();
		c.setNumeroDaConta(numeroDaConta);
		System.out.print("Digite o nome do usuário da conta: ");
		String nomeUsuarioConta = sc.next();
		c.setNomeTitularDaConta(nomeUsuarioConta);
		c.DepositoInicial();
		System.out.println("Dados da conta:");
		System.out.println(c.toString());
		System.out.print("Valor de depósito: ");
		double valorDeposito = sc.nextDouble();
		c.Deposito(valorDeposito);
		System.out.println("Dados da conta:");
		System.out.println(c.toString());
		System.out.print("Valor do saque: ");
		double valorSaque = sc.nextDouble();
		c.Saque(valorSaque);
		System.out.println("Dados da conta:");
		System.out.println(c.toString());
		
		sc.close();		
	}

}
