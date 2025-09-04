import java.util.*; // Importa a biblioteca java.util, que contém a classe Scanner

// Declaração da classe chamada "SomarDoisNumero"
class SomarDoisNumero {

    // Criação de um objeto Scanner (para ler dados digitados pelo usuário)
    public static Scanner sc = new Scanner(System.in);

    // Método principal, ponto de entrada do programa
    public static void main (String[] args){

        // Declaração de variáveis do tipo inteiro
        int num1, num2, soma;

        // Entrada de dados
        // Pede para o usuário digitar o primeiro número
        System.out.println("Digite um numero");
        num1 = sc.nextInt(); // Lê o valor digitado e armazena em num1

        // Pede para o usuário digitar o segundo número
        System.out.println("Digite outro numero");
        num2 = sc.nextInt(); // Lê o valor digitado e armazena em num2

        // ---- Processamento ----
        // Realiza a soma dos dois números
        soma = num1 + num2;

        // ---- Saída de dados ----
        // Mostra o resultado da soma na tela
        System.out.println("Soma: " + soma);
    }
}
