public class Calculadora {

    double numero1;
    double numero2;
    double resultado;

    public void exibirResultado(){
        System.out.println("Resultado = " + resultado);

    }
    public void somar(){
        resultado = numero1 + numero2;

    }
    //Metodo com retorno
    public double subtrair(){
        return numero1 - numero2;

    }
    //Metodo com parámetro com retorno
    public String exibir (double valor, String operacao) {
        return operacao + " = " + valor;
    }

    //Metodo sem parametro e com retorno
        public double multiplicar () {
            return numero1 * numero2;
        }

           // public void dividir (String operacao) {
                //System.out.println(operacao + "=" + numero1 / numero2);
    public String dividir() {
    if(numero2>0){
        resultado = numero1 / numero2;
        return "Divisão = " + resultado;
    }
        return "Não é possível dividir";

    }
}


