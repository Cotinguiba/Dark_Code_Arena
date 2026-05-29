//6 - Tabuada
//Crie um programa que peça um número inteiro e exiba a tabuada desse
//número de 1 até 10.

import static java.lang.IO.*;

void main() {

    int num = Integer.parseInt(readln("Digite o numero da tabuada: "));

    for (int i = 0; i <= 10; i++){
        println(num + " x " + i +" = " + (num * i));
    }
}