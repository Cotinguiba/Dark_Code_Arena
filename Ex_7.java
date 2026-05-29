//7 - Soma dos Números
//Peça ao usuário para digitar 5 números inteiros.
//Ao final, o programa deverá mostrar:
//A soma de todos os números digitados.

import static java.lang.IO.*;

void main() {

    int soma = 0;

    for(int i = 1;i <= 5; i++){
        int num = Integer.parseInt(readln("Informe o " + i + "° numero: "));
        soma = soma + num;
    }
    print("Resultado das somas = " + soma);
}