import java.util.Scanner;

public class TesteCalculadora {
    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);
        System.out.println("Calculadora");
        Calculadora calculadora = new Calculadora();
        System.out.println("Digite o 1° número: ");
        calculadora.numero1 = leitor.nextDouble();
        System.out.println("Digite o 2° número: ");
        calculadora.numero2 = leitor.nextDouble();
        calculadora.somar();
        //calculadora.exibirResultado();
        System.out.println(calculadora.exibir(calculadora.resultado, "Soma"));

       //Jeito 1 de fazer
        //System.out.println("Subtração = " + calculadora.subtrair());

        //Jeito 2 de fazer
        double sub = calculadora.subtrair();
        //System.out.println(sub);
        System.out.println(calculadora.exibir(sub, "Subtração"));

        System.out.println("Multiplicação = " + calculadora.multiplicar());

        //calculadora.dividir("Dividir");

    }
}
