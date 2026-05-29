//1 - Verificador de Número positivo, negativo ou zero
//Crie um programa que leia um número inteiro informado pelo usuário.
//O programa deverá analisar o valor digitado e exibir:
//"Número positivo"
//
//→ caso o número seja maior que zero.
//
//"Número negativo"
//
//→ caso o número seja menor que zero.
//
//"Zero"
//→ caso o valor digitado seja exatamente zero.

import static java.lang.IO.*;

static void main() {

    int numero = Integer.parseInt(readln("Digite o numero que deseja verificar: "));

    if(numero < 0){
        println("Número negativo");
    }else if (numero > 0){
        println("Número positivo");
    }else {
        println("Zero");
    }
}