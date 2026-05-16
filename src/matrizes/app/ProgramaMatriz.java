package matrizes.app;
import service.MatrizService; //importa o outro pacote

public class ProgramaMatriz {
	public static void main(String[] args) {
	MatrizService teste = new MatrizService(); //cria um objeto de teste
	
	teste.MatrizA(); // executa a matriz A
	teste.MatrizB(); // executa a B
	teste.SomaMatrizes(); //soma as duas
	}

}
