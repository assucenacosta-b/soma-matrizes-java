package service;

import javax.swing.JOptionPane;

public class MatrizService {
	
	private int MatrizA[][];
	private int MatrizB[][];

	  private int lerNumeroInteiro(String mensagem) { //verificação de inteiro
	        while (true) {
	            try {
	                String input = JOptionPane.showInputDialog(null, mensagem);
	                return Integer.parseInt(input); // faz com que aceite o numero
	            } catch (NumberFormatException e) { // caso nao foi um numero digitado ele executa a mensagem a baixo
	                JOptionPane.showMessageDialog(null, "Valor invalido!","Erro! Apenas numeros",JOptionPane.ERROR_MESSAGE); //faz com que ocorra uma mensagem de erro
	            }
	        }
	    }
	  
	public void MatrizA() { //Primeira matriz
	this.MatrizA = new int[2][2];

    for(int i = 0; i < 2; i++) { //passa pela matriz toda
		for(int j = 0; j < 2; j++) {
			 MatrizA[i][j] = lerNumeroInteiro( "Digite um numero para formar uma matriz: ");//pede ao usuario para digitar os numeros
		}
	}
	String matriz = ""; //cria uma string pra começar
	for(int i = 0; i < 2; i++) { //percorre as linhas e colunas
		for(int j = 0; j < 2; j++) {
			matriz += MatrizA[i][j] + "  "; 
		} 
		matriz += "\n"; 
	}
	 JOptionPane.showMessageDialog(null, matriz); //mostra a matriz na tela

	}

	
	//mesma coisa que foi feita com a matriz A
	public void MatrizB() {
		this.MatrizB = new int[2][2];
	
	for(int i = 0; i < 2; i++) {
		for(int j = 0; j < 2; j++) {
				 MatrizB[i][j] = lerNumeroInteiro("Digite mais numeros para formar outra matriz: ");
			}
	}
			String matriz = "";
			for(int i = 0; i < 2; i++) {
				for(int j = 0; j < 2; j++) {
					matriz += MatrizB[i][j] + "  ";
				}
					matriz += "\n";
			}
		JOptionPane.showConfirmDialog(null, matriz);
				 
	}
	
	//vai somar as duas matrizes(A e B)
	public void SomaMatrizes() {
		 int[][] Resultado = new int[2][2]; //informa que tem 2 linhas e 2 colunas
		 for (int i = 0; i < 2; i++) { //percorre as linhas e colunas
				for (int j = 0; j < 2; j++) {
					Resultado[i][j] = this.MatrizA[i][j] + this.MatrizB[i][j]; //soma
					//Resultado[i][j] = MatrizA[i][j] + MatrizB[i][j]
				}
			}
		 String soma = ""; // esse bloco percorre tudo e mostra o resultado
		 for (int i = 0; i < 2; i++) {
				for (int j = 0; j < 2; j++) {
					soma += Resultado[i][j] + "";
				}
				soma+= "\n";
		 }

		   JOptionPane.showConfirmDialog(null, soma); //mostra o resultado
	}

    //construtores para a criação do objeto no main	
	public MatrizService(int[][] matrizA, int[][] matrizB) {
		this.MatrizA = matrizA;
		this.MatrizB = matrizB;
	}
	public MatrizService() {
		
	}

	//e os get e set
	public int[][] getMatrizA() {
		return MatrizA;
	}

	public void setMatrizA(int[][] matrizA) {
		this.MatrizA = matrizA;
	}

	public int[][] getMatrizB() {
		return MatrizB;
	}

	public void setMatrizB(int[][] matrizB) {
		this.MatrizB = matrizB;
	}

}