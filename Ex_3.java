//3 - Calculadora de Desconto
//Uma loja oferece descontos de acordo com o valor da compra:
//Compras acima de R$ 500 → desconto de 20%
//Compras entre R$ 200 e R$ 500 → desconto de 10%
//Compras abaixo de R$ 200 → sem desconto
//Crie um programa que leia o valor da compra e informe:
//1.O valor original
//2.O percentual de desconto
//3.O valor final da compra

import static java.lang.IO.*;

void main() {


    for (;;) {

        String valor = (readln("Informe o valor da compra ou digite fim para sair: "));

        if (valor.equalsIgnoreCase("fim")){
            break;
        }

        float valor1 = Float.parseFloat(valor);

        if (valor1 > 500) {
            double valor2 = valor1 - valor1 * 0.2;
            println("Valor da compra: R$ " + valor);
            println("Desconto de 20%");
            println("Valor do desconto: R$ " + (valor1 * 0.2));
            println("Valor total com desconto: R$ " + valor2);
            println("");
        } else if (valor1 >= 200) {
            double valor2 = valor1 - valor1 * 0.1;
            println("Valor da compra: R$ " + valor1);
            println("Desconto de 10%");
            println("Valor do desconto: R$ " + (valor1 * 0.1));
            println("Valor total com desconto: R$ " + valor2);
            println("");
        } else {
            println("Valor da compra: R$ " + valor1);
            println("Sem Desconto");
            println("");
        }
    }
    println("Sistema encerrado !!!");
}